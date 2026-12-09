import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.*;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Resolves RusherHack's member call sites to the java.lang.reflect members they refer to.
 *
 * The client's own bootstrap delegates to
 *
 *     h(Lookup, MutableCallSite, String name, MethodType, long k, long l) -> MethodHandle
 *
 * and that method obtains the member from two package helpers, `E(long,long) -> Field` and
 * `F(long,long) -> Method`. Calling those directly yields the declaring class, name and type of the
 * member without building or invoking any MethodHandle.
 *
 * Output TSV: class \t method \t desc \t ordinal \t indyName \t indyDesc \t kind \t owner \t name \t type \t static
 *
 * Args: jar  classes-file(UTF-8, one binary name per line)  out.tsv
 */
public final class MemberResolve {

    private static ClassLoader LOADER;
    private static ZipFile ZIP;

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        List<String> names = Files.readAllLines(Paths.get(args[1]), StandardCharsets.UTF_8);
        Path out = Paths.get(args[2]);

        List<URL> urls = new ArrayList<>();
        urls.add(jar.toUri().toURL());
        for (String lib : System.getProperty("libs", "").split(java.io.File.pathSeparator)) {
            if (!lib.isBlank()) urls.add(Paths.get(lib).toUri().toURL());
        }
        LOADER = new URLClassLoader(urls.toArray(new URL[0]), ClassLoader.getPlatformClassLoader());

        List<String> rows = new ArrayList<>();
        List<String> diag = new ArrayList<>();
        diag.add("class\tsites\tresolved\terror");
        int classes = 0, sites = 0, resolved = 0;

        try (ZipFile zip = new ZipFile(jar.toFile())) {
            ZIP = zip;
            for (String raw : names) {
                String name = raw.trim();
                if (name.isEmpty() || name.startsWith("#")) continue;
                byte[] bytes;
                try (var in = zip.getInputStream(zip.getEntry(name.replace('.', '/') + ".class"))) {
                    bytes = in.readAllBytes();
                }
                ClassNode cn = new ClassNode();
                try {
                    new ClassReader(bytes).accept(cn, 0);
                } catch (Throwable t) {
                    diag.add(name + "	0	0	read:" + t.getClass().getSimpleName());
                    continue;
                }
                classes++;
                Method fieldLookup = null, methodLookup = null;
                Class<?> clazz;
                try {
                    clazz = Class.forName(name, true, LOADER);
                } catch (Throwable t) {
                    diag.add(name + "\t0\t0\tinit:" + root(t).getClass().getSimpleName());
                    continue;
                }
                try {
                    for (Method m : clazz.getDeclaredMethods()) {
                        if (!Modifier.isStatic(m.getModifiers())) continue;
                        Class<?>[] p = m.getParameterTypes();
                        if (p.length != 2 || p[0] != long.class || p[1] != long.class) continue;
                        if (m.getReturnType() == Field.class) fieldLookup = m;
                        if (m.getReturnType() == Method.class) methodLookup = m;
                    }
                } catch (Throwable t) {
                    diag.add(name + "\t0\t0\tmembers:" + root(t).getClass().getSimpleName());
                    continue;
                }
                if (fieldLookup == null && methodLookup == null) {
                    diag.add(name + "\t0\t0\tno-member-lookup");
                    continue;
                }
                if (fieldLookup != null) fieldLookup.setAccessible(true);
                if (methodLookup != null) methodLookup.setAccessible(true);

                // per-method seed constant, exactly as the prologue computes it
                int classSites = 0, classResolved = 0;
                for (MethodNode mn : cn.methods) {
                    Map<Integer, Long> slotC = new HashMap<>();
                    Map<Integer, String[]> slotSeed = new HashMap<>();
                    int ordinal = 0;
                    for (AbstractInsnNode cur : mn.instructions.toArray()) {
                        if (cur instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC && f.desc.equals("J")) {
                            AbstractInsnNode a1 = cur.getNext();
                            if (a1 instanceof LdcInsnNode ld && ld.cst instanceof Long
                                    && a1.getNext() != null && a1.getNext().getOpcode() == Opcodes.LXOR
                                    && a1.getNext().getNext() instanceof VarInsnNode st
                                    && st.getOpcode() == Opcodes.LSTORE) {
                                slotC.put(st.var, (Long) ld.cst);
                                slotSeed.put(st.var, new String[]{f.owner, f.name});
                            }
                        }
                        if (!(cur instanceof InvokeDynamicInsnNode indy)) continue;
                        ordinal++;
                        if (indy.desc.startsWith("(IJ)")) continue;
                        classSites++;
                        sites++;

                        AbstractInsnNode p1 = cur.getPrevious();
                        AbstractInsnNode p2 = p1 == null ? null : p1.getPrevious();
                        if (!(p1 instanceof VarInsnNode l2) || l2.getOpcode() != Opcodes.LLOAD) continue;
                        if (!(p2 instanceof LdcInsnNode kl) || !(kl.cst instanceof Long)) continue;
                        Long c = slotC.get(l2.var);
                        String[] seedRef = slotSeed.get(l2.var);
                        if (c == null || seedRef == null) continue;
                        Long seed = seed(seedRef[0], seedRef[1]);
                        if (seed == null) continue;
                        long l = seed ^ c;
                        long k = (Long) kl.cst;

                        String kind = null, owner = null, member = null, type = null;
                        boolean isStatic = false;
                        try {
                            if (fieldLookup != null) {
                                Field f = (Field) fieldLookup.invoke(null, k, l);
                                kind = "F";
                                owner = f.getDeclaringClass().getName();
                                member = f.getName();
                                type = f.getType().getName();
                                isStatic = Modifier.isStatic(f.getModifiers());
                            }
                        } catch (Throwable ignored) {
                        }
                        if (kind == null && methodLookup != null) {
                            try {
                                Method m = (Method) methodLookup.invoke(null, k, l);
                                kind = "M";
                                owner = m.getDeclaringClass().getName();
                                member = m.getName();
                                StringBuilder sig = new StringBuilder(m.getReturnType().getName()).append('(');
                                Class<?>[] ps = m.getParameterTypes();
                                for (int i = 0; i < ps.length; i++) {
                                    if (i > 0) sig.append(',');
                                    sig.append(ps[i].getName());
                                }
                                type = sig.append(')').toString();
                                isStatic = Modifier.isStatic(m.getModifiers());
                            } catch (Throwable ignored) {
                            }
                        }
                        if (kind == null) continue;
                        classResolved++;
                        resolved++;
                        rows.add(name + "\t" + mn.name + "\t" + mn.desc + "\t" + ordinal + "\t" + indy.name
                                + "\t" + indy.desc + "\t" + kind + "\t" + owner + "\t" + member + "\t" + type
                                + "\t" + (isStatic ? "1" : "0") + "\t" + k + "\t" + c);
                    }
                }
                diag.add(name + "\t" + classSites + "\t" + classResolved + "\t");
            }
        }

        Files.write(out, rows, StandardCharsets.UTF_8);
        Files.write(out.resolveSibling("members-diag.tsv"), diag, StandardCharsets.UTF_8);
        System.out.println("classes=" + classes + " memberSites=" + sites + " resolved=" + resolved);
    }

    private static Long seed(String ownerInternal, String name) {
        try {
            Class<?> c = Class.forName(ownerInternal.replace('/', '.'), true, LOADER);
            Field f = c.getDeclaredField(name);
            f.setAccessible(true);
            if (f.getType() == long.class) return f.getLong(null);
        } catch (Throwable ignored) {
        }
        return constantSeed(ownerInternal, name);
    }

    private static Long constantSeed(String ownerInternal, String name) {
        try {
            ZipEntry e = ZIP.getEntry(ownerInternal + ".class");
            if (e == null) return null;
            byte[] b;
            try (var in = ZIP.getInputStream(e)) {
                b = in.readAllBytes();
            }
            ClassNode cn = new ClassNode();
            new ClassReader(b).accept(cn, 0);
            for (MethodNode mn : cn.methods) {
                if (!mn.name.equals("<clinit>")) continue;
                AbstractInsnNode[] ins = mn.instructions.toArray();
                for (int i = 1; i < ins.length; i++) {
                    if (!(ins[i] instanceof FieldInsnNode f) || f.getOpcode() != Opcodes.PUTSTATIC) continue;
                    if (!f.name.equals(name) || !f.desc.equals("J")) continue;
                    if (ins[i - 1] instanceof LdcInsnNode ld && ld.cst instanceof Long l) return l;
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static Throwable root(Throwable t) {
        Throwable c = t;
        while (c.getCause() != null && c.getCause() != c) c = c.getCause();
        return c;
    }
}
