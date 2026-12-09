import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.LdcInsnNode;
import jdk.internal.org.objectweb.asm.tree.MethodInsnNode;
import jdk.internal.org.objectweb.asm.tree.MethodNode;

import java.io.BufferedWriter;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Align dist classes to a candidate jar by method shape, with no pair file.
 *
 * Two builds of the same client share method bodies; string constants differ because one has markers
 * where the other has ciphertexts. So the shape excludes LDCs and accessor calls, and a class is
 * identified by how many of its methods have an exact shape twin in the candidate.
 *
 *   java AutoAlign <distJar> <candidateJar> <outTsv>
 */
public final class AutoAlign {

    private static final String ACCESSOR_DESC = "(Ljava/lang/String;)Ljava/lang/String;";
    private static final String ACCESSOR_DESC_L = "(Ljava/lang/String;J)Ljava/lang/String;";

    private static final class Shape {
        String desc;
        List<String> ops = new ArrayList<>();
        List<String> sites = new ArrayList<>();
        List<Long> siteKeys = new ArrayList<>();
        String key;
    }

    private static final class Cand {
        String name;
        Map<String, Shape> byKey = new HashMap<>();

        Cand(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) throws Exception {
        Path distJar = Paths.get(args[0]);
        Path candJar = Paths.get(args[1]);
        Path out = Paths.get(args[2]);

        // index candidate classes by method shape key
        Map<String, List<Cand>> byKey = new HashMap<>();
        List<Cand> cands = new ArrayList<>();
        try (ZipFile zip = new ZipFile(candJar.toFile())) {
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
                Cand c = new Cand(cn.name.replace('/', '.'));
                for (MethodNode mn : cn.methods) {
                    Shape s = shape(mn);
                    c.byKey.put(s.key, s);
                    byKey.computeIfAbsent(s.key, k -> new ArrayList<>()).add(c);
                }
                cands.add(c);
            }
        }
        System.out.println("candidate classes=" + cands.size() + " shapeKeys=" + byKey.size());

        int distClasses = 0;
        int matchedClasses = 0;
        int marked = 0;
        int mapped = 0;
        int readable = 0;
        try (ZipFile zip = new ZipFile(distJar.toFile());
             BufferedWriter w = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            w.write("distClass\torigClass\tmethod\tmarker\tsiteKey\torigString\n");
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode dcn = new ClassNode();
                try (var in = zip.getInputStream(e)) {
                    new ClassReader(in.readAllBytes()).accept(dcn, 0);
                } catch (Throwable t) {
                    continue;
                }
                List<Shape> shapes = new ArrayList<>();
                boolean has = false;
                for (MethodNode mn : dcn.methods) {
                    Shape s = shape(mn);
                    shapes.add(s);
                    for (String site : s.sites) {
                        if (site.startsWith("<enc:")) {
                            has = true;
                        }
                    }
                }
                if (!has) {
                    continue;
                }
                distClasses++;

                // score candidates by matching shape keys
                Map<Cand, Integer> score = new LinkedHashMap<>();
                for (Shape s : shapes) {
                    for (Cand c : byKey.getOrDefault(s.key, List.of())) {
                        score.merge(c, 1, Integer::sum);
                    }
                }
                Cand best = null;
                int bestScore = 0;
                for (var en2 : score.entrySet()) {
                    if (en2.getValue() > bestScore) {
                        best = en2.getKey();
                        bestScore = en2.getValue();
                    }
                }
                if (best == null || bestScore < 2) {
                    continue;
                }
                matchedClasses++;
                for (Shape s : shapes) {
                    Shape o = best.byKey.get(s.key);
                    if (o == null) {
                        continue;
                    }
                    int n = Math.min(s.sites.size(), o.sites.size());
                    for (int i = 0; i < n; i++) {
                        String mark = s.sites.get(i);
                        if (!mark.startsWith("<enc:")) {
                            continue;
                        }
                        marked++;
                        String p = o.sites.get(i);
                        if (p.startsWith("<enc:")) {
                            continue;
                        }
                        mapped++;
                        if (isReadable(p)) {
                            readable++;
                        }
                        String keyHex = Long.toHexString(s.siteKeys.get(i));
                        w.write(dcn.name.replace('/', '.') + "\t" + best.name + "\t" + s.desc
                                + "\t" + mark + "\t" + keyHex + "\t" + p + "\n");
                    }
                }
            }
        }
        System.out.println("distClasses=" + distClasses + " matched=" + matchedClasses
                + " markers=" + marked + " mapped=" + mapped + " readable=" + readable);
        System.out.println("written: " + out.getFileName());
    }

    private static Shape shape(MethodNode mn) {
        Shape s = new Shape();
        s.desc = mn.name + mn.desc;
        for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
            if (ins instanceof LdcInsnNode ldc) {
                if (ldc.cst instanceof String str) {
                    s.sites.add(str);
                    // the site's key constant usually follows the marker itself
                    s.siteKeys.add(0L);
                } else if (ldc.cst instanceof Long lv && !s.sites.isEmpty()) {
                    int last = s.sites.size() - 1;
                    if (s.siteKeys.get(last) == 0L) {
                        s.siteKeys.set(last, lv);
                    }
                }
                continue;
            }
            if (ins instanceof MethodInsnNode mi
                    && (ACCESSOR_DESC.equals(mi.desc) || ACCESSOR_DESC_L.equals(mi.desc))) {
                continue;
            }
            s.ops.add(Integer.toString(ins.getOpcode()));
        }
        s.key = s.desc + "|" + String.join(",", s.ops) + "|" + s.sites.size();
        return s;
    }

    private static boolean isReadable(String s) {
        if (s.length() < 3) {
            return false;
        }
        int letters = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 0x20 || c > 0x7E) {
                return false;
            }
            if (Character.isLetter(c)) {
                letters++;
            }
        }
        return letters >= s.length() * 0.5;
    }

    private AutoAlign() {
    }
}
