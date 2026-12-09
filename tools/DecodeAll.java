import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.LdcInsnNode;

import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Decode <enc:...> markers offline, pair by pair, without touching the shell.
 *
 * The renamer replaced a class's ciphertext constants with markers of the SAME LENGTH, so a marker
 * of length N in the renamed class corresponds to an N-character constant in the original class.
 * Feeding those constants to that class's own (String)String accessor -- a pure character cipher --
 * produces the plaintexts.
 *
 *   java DecodeAll <distJar> <origJar> <pairTsv> [<cp entry>...]
 *
 * pairTsv rows: distClass \t origClass \t ...
 */
public final class DecodeAll {

    public static void main(String[] args) throws Exception {
        Path distJar = Paths.get(args[0]);
        Path origJar = Paths.get(args[1]);
        Path pairs = Paths.get(args[2]);

        List<URL> urls = new ArrayList<>();
        urls.add(origJar.toUri().toURL());
        for (int i = 3; i < args.length; i++) {
            urls.add(Paths.get(args[i]).toUri().toURL());
        }
        URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]),
                ClassLoader.getPlatformClassLoader());

        Map<String, String> distToOrig = new HashMap<>();
        for (String line : Files.readAllLines(pairs, StandardCharsets.UTF_8)) {
            String[] c = line.split("\t");
            if (c.length >= 2 && !c[0].startsWith("distClass")) {
                distToOrig.putIfAbsent(c[0], c[1]);
            }
        }
        System.out.println("pairs: " + distToOrig.size());

        Map<String, ClassNode> origNodes = new HashMap<>();
        Map<String, Set<String>> distMarkers = new HashMap<>();
        try (ZipFile zip = new ZipFile(distJar.toFile())) {
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode cn = new ClassNode();
                try (var in = zip.getInputStream(e)) {
                    new ClassReader(in.readAllBytes()).accept(cn, 0);
                } catch (Throwable t) {
                    continue;
                }
                Set<String> marks = new LinkedHashSet<>();
                for (var mn : cn.methods) {
                    for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                        if (ins instanceof LdcInsnNode ldc && ldc.cst instanceof String s
                                && s.startsWith("<enc:") && s.endsWith(">")) {
                            marks.add(s);
                        }
                    }
                }
                if (!marks.isEmpty()) {
                    distMarkers.put(cn.name.replace('/', '.'), marks);
                }
            }
        }
        System.out.println("dist classes with markers: " + distMarkers.size());

        try (ZipFile zip = new ZipFile(origJar.toFile())) {
            for (String cls : distMarkers.keySet()) {
                String orig = distToOrig.get(cls);
                if (orig == null) {
                    continue;
                }
                ZipEntry e = zip.getEntry(orig.replace('.', '/') + ".class");
                if (e == null) {
                    continue;
                }
                ClassNode cn = new ClassNode();
                try (var in = zip.getInputStream(e)) {
                    new ClassReader(in.readAllBytes()).accept(cn, 0);
                } catch (Throwable t) {
                    continue;
                }
                origNodes.put(cls, cn);
            }
        }
        System.out.println("orig nodes resolved: " + origNodes.size());

        int pairsDone = 0;
        int readable = 0;
        for (Map.Entry<String, Set<String>> entry : distMarkers.entrySet()) {
            String cls = entry.getKey();
            ClassNode origNode = origNodes.get(cls);
            if (origNode == null) {
                continue;
            }
            Set<Integer> lengths = new LinkedHashSet<>();
            for (String m : entry.getValue()) {
                lengths.add(m.length());
            }
            Class<?> c;
            try {
                c = Class.forName(origNode.name.replace('/', '.'), true, loader);
            } catch (Throwable t) {
                continue;
            }
            List<Method> acc = new ArrayList<>();
            for (Method m : c.getDeclaredMethods()) {
                Class<?>[] p = m.getParameterTypes();
                if (Modifier.isStatic(m.getModifiers()) && p.length == 1 && p[0] == String.class
                        && m.getReturnType() == String.class) {
                    m.setAccessible(true);
                    acc.add(m);
                }
            }
            if (acc.isEmpty()) {
                continue;
            }
            pairsDone++;
            Set<String> consts = new LinkedHashSet<>();
            for (var mn : origNode.methods) {
                for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                    if (ins instanceof LdcInsnNode ldc && ldc.cst instanceof String s
                            && lengths.contains(s.length()) && !s.startsWith("<enc:")) {
                        consts.add(s);
                    }
                }
            }
            for (String s : consts) {
                for (Method m : acc) {
                    String out = call(m, s);
                    if (out != null && looksReal(out)) {
                        System.out.println("REAL\t" + cls + "\t" + s.length() + "\t" + repr(out));
                        readable++;
                    }
                }
            }
        }
        System.out.println("pairs processed=" + pairsDone + " readable plaintexts=" + readable);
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
        for (int i = 0; i < Math.min(s.length(), 48); i++) {
            char ch = s.charAt(i);
            b.append(ch >= 0x20 && ch < 0x7F ? ch : '.');
        }
        return b.toString();
    }

    private DecodeAll() {
    }
}
