import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.LdcInsnNode;

import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Decrypt a class's own string constants with that class's own (String)String accessor.
 *
 * The accessor is a length-preserving character cipher, so the ciphertexts to feed it are the
 * class file's string constants. The renamer replaced exactly these with <enc:...> ids in the
 * renamed jar; the original jar still has them.
 *
 *   java ConstDecode <jar> <class> [<cp entry>...]
 */
public final class ConstDecode {

    public static void main(String[] args) throws Exception {
        String jar = args[0];
        String cls = args[1];
        List<URL> urls = new ArrayList<>();
        urls.add(Paths.get(jar).toUri().toURL());
        for (int i = 2; i < args.length; i++) {
            urls.add(Paths.get(args[i]).toUri().toURL());
        }
        URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]),
                ClassLoader.getPlatformClassLoader());

        byte[] bytes = null;
        try (ZipFile zip = new ZipFile(new File(jar))) {
            ZipEntry e = zip.getEntry(cls.replace('.', '/') + ".class");
            if (e != null) {
                try (var in = zip.getInputStream(e)) {
                    bytes = in.readAllBytes();
                }
            }
        }
        if (bytes == null) {
            System.out.println("class file not found in jar: " + cls);
            return;
        }
        ClassNode cn = new ClassNode();
        new ClassReader(bytes).accept(cn, 0);

        Set<String> constants = new LinkedHashSet<>();
        for (var mn : cn.methods) {
            for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                if (ins instanceof LdcInsnNode ldc && ldc.cst instanceof String s && !s.isEmpty()
                        && !s.startsWith("<enc:")) {
                    constants.add(s);
                }
            }
        }
        System.out.println("class=" + cls + " stringConstants=" + constants.size());

        Class<?> c;
        try {
            c = Class.forName(cls, true, loader);
        } catch (Throwable t) {
            System.out.println("LOAD FAIL " + t);
            return;
        }
        List<Method> methods = new ArrayList<>();
        for (Method m : c.getDeclaredMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (Modifier.isStatic(m.getModifiers()) && p.length == 1 && p[0] == String.class
                    && m.getReturnType() == String.class) {
                m.setAccessible(true);
                methods.add(m);
            }
        }
        System.out.println("accessors=" + methods.size());
        int shown = 0;
        for (String s : constants) {
            for (Method m : methods) {
                String out = call(m, s);
                if (out == null) {
                    continue;
                }
                boolean real = looksReal(out);
                if (real || shown < 6) {
                    System.out.println((real ? "REAL " : "raw  ") + "len=" + s.length()
                            + " in=" + repr(s) + " out=" + repr(out));
                    if (real) {
                        shown++;
                    }
                }
            }
        }
        System.out.println("readable outputs: " + shown);
    }

    private static String call(Method m, String s) {
        try {
            Object r = m.invoke(null, s);
            return (r instanceof String) ? (String) r : null;
        } catch (Throwable t) {
            return null;
        }
    }

    private static boolean looksReal(String s) {
        if (s.length() < 3 || s.length() > 200) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < 0x20 || ch > 0x7E) {
                return false;
            }
        }
        int letters = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetter(s.charAt(i))) {
                letters++;
            }
        }
        if (letters < s.length() * 0.5) {
            return false;
        }
        return s.matches(".*[A-Za-z]{2,} [A-Za-z0-9'(),.:;%\\-]+.*")
                || s.matches("[A-Z][A-Z0-9_]{2,}")
                || s.matches("[a-z][a-z0-9_.]{3,}");
    }

    private static String repr(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < Math.min(s.length(), 44); i++) {
            char ch = s.charAt(i);
            b.append(ch >= 0x20 && ch < 0x7F ? ch : '.');
        }
        return b.toString();
    }

    private ConstDecode() {
    }
}
