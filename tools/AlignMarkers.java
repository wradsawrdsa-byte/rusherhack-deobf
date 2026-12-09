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
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Map <enc:ID> markers to plaintexts by aligning methods on their non-string shape.
 *
 * In this jar the string sites are `accessor("<enc:ID>")`; in the readable jar they are plaintext
 * literals with the accessor call gone. So the shape to compare excludes both LDCs and accessor
 * invocations, and site i in one method corresponds to site i in the other.
 *
 *   java AlignMarkers <distJar> <origJar> <pairTsv> <outTsv>
 */
public final class AlignMarkers {

    private static final String ACCESSOR_DESC = "(Ljava/lang/String;)Ljava/lang/String;";

    private static final class Shape {
        String desc;
        final List<String> opcodes = new ArrayList<>();
        final List<String> sites = new ArrayList<>();

        Shape(String desc) {
            this.desc = desc;
        }
    }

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

        Map<String, ClassNode> origByDist = new HashMap<>();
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
                origByDist.put(e.getKey(), cn);
            }
        }

        int marked = 0;
        int mapped = 0;
        int aligned = 0;
        int relaxed = 0;
        int classesDone = 0;
        try (ZipFile zip = new ZipFile(distJar.toFile());
             BufferedWriter w = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            w.write("distClass\tmethod\tdesc\tmarker\tplaintext\n");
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
                if (!hasMarker(dcn)) {
                    continue;
                }
                ClassNode ocn = origByDist.get(dname);
                if (ocn == null) {
                    continue;
                }
                classesDone++;
                Map<String, List<Shape>> byDesc = new HashMap<>();
                for (MethodNode mn : ocn.methods) {
                    byDesc.computeIfAbsent(mn.desc, k -> new ArrayList<>()).add(shape(mn));
                }
                for (MethodNode mn : dcn.methods) {
                    Shape ds = shape(mn);
                    List<Shape> cands = byDesc.get(mn.desc);
                    if (cands == null) {
                        continue;
                    }
                    Shape os = null;
                    for (Shape c : cands) {
                        if (c.opcodes.equals(ds.opcodes) && c.sites.size() == ds.sites.size()) {
                            os = c;
                            break;
                        }
                    }
                    if (os == null) {
                        for (Shape c : cands) {
                            if (c.sites.size() == ds.sites.size()) {
                                os = c;
                                relaxed++;
                                break;
                            }
                        }
                    }
                    if (os == null) {
                        continue;
                    }
                    aligned++;
                    int n = Math.min(ds.sites.size(), os.sites.size());
                    for (int i = 0; i < n; i++) {
                        String mark = ds.sites.get(i);
                        if (!mark.startsWith("<enc:") || !mark.endsWith(">")) {
                            continue;
                        }
                        marked++;
                        String ps = os.sites.get(i);
                        if (ps.startsWith("<enc:")) {
                            continue;
                        }
                        mapped++;
                        w.write(dname + "\t" + mn.name + "\t" + mn.desc + "\t" + mark + "\t" + ps + "\n");
                    }
                }
            }
        }
        System.out.println("classes=" + classesDone + " alignedMethods=" + aligned
                + " relaxed=" + relaxed + " markers=" + marked + " mapped=" + mapped);
    }

    private static boolean hasMarker(ClassNode cn) {
        for (MethodNode mn : cn.methods) {
            for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                if (ins instanceof LdcInsnNode ldc && ldc.cst instanceof String s && s.startsWith("<enc:")) {
                    return true;
                }
            }
        }
        return false;
    }

    private static Shape shape(MethodNode mn) {
        Shape s = new Shape(mn.desc);
        for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
            if (ins instanceof LdcInsnNode ldc) {
                if (ldc.cst instanceof String str) {
                    s.sites.add(str);
                }
                continue;
            }
            if (ins instanceof MethodInsnNode mi && ACCESSOR_DESC.equals(mi.desc)) {
                // the accessible jar has no accessor call here, so it must not affect the shape
                continue;
            }
            s.opcodes.add(Integer.toString(ins.getOpcode()));
        }
        return s;
    }

    private AlignMarkers() {
    }
}
