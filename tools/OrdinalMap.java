import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.LdcInsnNode;
import jdk.internal.org.objectweb.asm.tree.MethodNode;

import java.io.BufferedWriter;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Map markers to plaintexts by whole-class constant order.
 *
 * If the renamer replaced a class's string constants in emission order, then a class with n markers
 * has exactly n constants in the readable jar and the i-th maps to the i-th. Classes where the
 * counts disagree are skipped rather than guessed at, and the count agreement is the evidence.
 *
 *   java OrdinalMap <distJar> <origJar> <pairTsv> <outTsv>
 */
public final class OrdinalMap {

    public static void main(String[] args) throws Exception {
        Path distJar = Paths.get(args[0]);
        Path origJar = Paths.get(args[1]);
        Path pairs = Paths.get(args[2]);
        Path out = Paths.get(args[3]);

        Map<String, String> distToOrig = new HashMap<>();
        for (String line : Files.readAllLines(pairs, StandardCharsets.UTF_8)) {
            String[] c = line.split("\t");
            if (c.length >= 2 && !c[0].startsWith("distClass")) {
                distToOrig.putIfAbsent(c[0], c[1]);
            }
        }

        Map<String, List<String>> origConsts = new HashMap<>();
        try (ZipFile zip = new ZipFile(origJar.toFile())) {
            for (var e : distToOrig.entrySet()) {
                ZipEntry z = zip.getEntry(e.getValue().replace('.', '/') + ".class");
                if (z == null) {
                    continue;
                }
                ClassNode cn = new ClassNode();
                try (var in = zip.getInputStream(z)) {
                    new ClassReader(in.readAllBytes()).accept(cn, 0);
                } catch (Throwable t) {
                    continue;
                }
                origConsts.put(e.getKey(), strings(cn, false));
            }
        }

        int classes = 0;
        int equal = 0;
        int mapped = 0;
        int readable = 0;
        try (ZipFile zip = new ZipFile(distJar.toFile());
             BufferedWriter w = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            w.write("distClass\tmarker\tplaintext\n");
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry z = en.nextElement();
                if (!z.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode dcn = new ClassNode();
                try (var in = zip.getInputStream(z)) {
                    new ClassReader(in.readAllBytes()).accept(dcn, 0);
                } catch (Throwable t) {
                    continue;
                }
                String dname = dcn.name.replace('/', '.');
                List<String> marks = strings(dcn, true);
                if (marks.isEmpty()) {
                    continue;
                }
                classes++;
                List<String> plain = origConsts.get(dname);
                if (plain == null) {
                    continue;
                }
                if (plain.size() != marks.size()) {
                    continue;
                }
                equal++;
                for (int i = 0; i < marks.size(); i++) {
                    String p = plain.get(i);
                    w.write(dname + "\t" + marks.get(i) + "\t" + p + "\n");
                    mapped++;
                    if (isReadable(p)) {
                        readable++;
                    }
                }
            }
        }
        System.out.println("classesWithMarkers=" + classes + " countMatch=" + equal
                + " mapped=" + mapped + " readableMapped=" + readable);
        System.out.println("written: " + out.getFileName());
    }

    private static List<String> strings(ClassNode cn, boolean markersOnly) {
        List<String> out = new ArrayList<>();
        for (MethodNode mn : cn.methods) {
            for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                if (ins instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                    boolean isMark = s.startsWith("<enc:") && s.endsWith(">");
                    if (markersOnly == isMark) {
                        out.add(s);
                    }
                }
            }
        }
        return out;
    }

    private static boolean isReadable(String s) {
        if (s.length() < 3) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 0x20 || c > 0x7E) {
                return false;
            }
        }
        int letters = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetter(s.charAt(i))) {
                letters++;
            }
        }
        return letters >= s.length() * 0.5;
    }

    private OrdinalMap() {
    }
}
