import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.*;

import java.lang.invoke.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Resolves RusherHack's member call sites by invoking the class's own resolver and revealing the
 * MethodHandle it returns.
 *
 * The bootstrap `m` only builds a self-configuring call site; the real work is done by an overload
 *
 *     h(Lookup, MutableCallSite, String, MethodType, long k, long l) -> MethodHandle
 *
 * which the bootstrap hands its arguments to. Calling that overload with the site's own (k, l) gives
 * a handle that still points at the member, so MethodHandles.Lookup.revealDirect can name it.
 *
 * Args: jar  binaryClassName  [maxSites]
 */
public final class MemberProbe {

    public static void main(String[] args) throws Exception {
        String jar = args[0];
        String name = args[1];
        int max = args.length > 2 ? Integer.parseInt(args[2]) : 8;
        if (name.startsWith("@")) {
            // class names are read from a UTF-8 file: obfuscated names do not survive the console charset
            name = java.nio.file.Files.readAllLines(Paths.get(name.substring(1)),
                    java.nio.charset.StandardCharsets.UTF_8).get(0).trim();
        }

        List<URL> urls = new ArrayList<>();
        urls.add(Paths.get(jar).toUri().toURL());
        for (String lib : System.getProperty("libs", "").split(java.io.File.pathSeparator)) {
            if (!lib.isBlank()) urls.add(Paths.get(lib).toUri().toURL());
        }
        URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]), ClassLoader.getPlatformClassLoader());
        Class<?> clazz = Class.forName(name, true, loader);
        MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(clazz, MethodHandles.lookup());

        byte[] bytes;
        try (ZipFile zip = new ZipFile(jar)) {
            try (var in = zip.getInputStream(zip.getEntry(name.replace('.', '/') + ".class"))) {
                bytes = in.readAllBytes();
            }
        }
        ClassNode cn = new ClassNode();
        new ClassReader(bytes).accept(cn, 0);

        Method resolver = null;
        for (Method m : clazz.getDeclaredMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (p.length == 6 && p[0] == MethodHandles.Lookup.class && p[1] == MutableCallSite.class
                    && p[2] == String.class && p[3] == MethodType.class
                    && p[4] == long.class && p[5] == long.class
                    && m.getReturnType() == MethodHandle.class) {
                resolver = m;
                break;
            }
        }
        if (resolver == null) {
            System.out.println("no resolver overload in " + name);
            return;
        }
        resolver.setAccessible(true);
        System.out.println("resolver " + resolver.getName());

        int total = 0, shown = 0, resolved = 0;
        for (MethodNode mn : cn.methods) {
            Map<Integer, Long> slotC = new HashMap<>();
            Map<Integer, String[]> slotSeed = new HashMap<>();
            for (AbstractInsnNode cur : mn.instructions.toArray()) {
                if (cur instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC && f.desc.equals("J")) {
                    AbstractInsnNode a1 = cur.getNext();
                    if (a1 instanceof LdcInsnNode ld && ld.cst instanceof Long
                            && a1.getNext() != null && a1.getNext().getOpcode() == Opcodes.LXOR
                            && a1.getNext().getNext() instanceof VarInsnNode st && st.getOpcode() == Opcodes.LSTORE) {
                        slotC.put(st.var, (Long) ld.cst);
                        slotSeed.put(st.var, new String[]{f.owner, f.name});
                    }
                }
                if (!(cur instanceof InvokeDynamicInsnNode indy)) continue;
                if (indy.desc.startsWith("(IJ)")) continue;
                total++;

                AbstractInsnNode p1 = cur.getPrevious();
                AbstractInsnNode p2 = p1 == null ? null : p1.getPrevious();
                if (!(p1 instanceof VarInsnNode l2) || l2.getOpcode() != Opcodes.LLOAD) continue;
                if (!(p2 instanceof LdcInsnNode kl) || !(kl.cst instanceof Long)) continue;
                Long c = slotC.get(l2.var);
                String[] seedRef = slotSeed.get(l2.var);
                if (c == null || seedRef == null) continue;
                Long seed = seed(seedRef[0], seedRef[1], loader);
                if (seed == null) continue;
                long ls = seed ^ c;
                long k = (Long) kl.cst;   // the member resolver XORs k with l itself

                if (shown++ >= max) continue;
                try {
                    MethodType type = MethodType.fromMethodDescriptorString(indy.desc, loader);
                    MutableCallSite cs = new MutableCallSite(type);
                    Object mh = resolver.invoke(null, lookup, cs, indy.name, type, k, ls);
                    MethodHandleInfo info = MethodHandles.lookup().revealDirect((MethodHandle) mh);
                    resolved++;
                    System.out.println("site " + mn.name + mn.desc + " " + indy.name + indy.desc);
                    System.out.println("   -> " + info.getDeclaringClass().getName() + "." + info.getName()
                            + "  kind=" + info.getReferenceKind() + "  type=" + info.getMethodType());
                } catch (Throwable t) {
                    Throwable cause = t;
                    while (cause.getCause() != null && cause.getCause() != cause) cause = cause.getCause();
                    System.out.println("site " + indy.name + indy.desc + " FAILED "
                            + cause.getClass().getSimpleName() + ": " + cause.getMessage());
                }
            }
        }
        System.out.println("member sites=" + total + " resolved(sample)=" + resolved);
        loader.close();
    }

    private static Long seed(String owner, String fieldName, ClassLoader loader) {
        try {
            Class<?> c = Class.forName(owner.replace('/', '.'), true, loader);
            Field f = c.getDeclaredField(fieldName);
            f.setAccessible(true);
            if (f.getType() == long.class) return f.getLong(null);
        } catch (Throwable ignored) {
        }
        return null;
    }
}
