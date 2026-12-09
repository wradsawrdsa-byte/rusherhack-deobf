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
 * Emit each marker with the method it sits in, plus that method's name in the readable jar.
 *
 * The hook logs calls keyed by the readable jar's class and method names, so this bridges the two:
 * same class pair from the trusted pair file, same method by descriptor, marker order preserved.
 *
 *   java PairForHook <distJar> <origJar> <pairTsv> <outTsv>
 */
public final class PairForHook {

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
                try (var in = zip.getInputStream(z)) {
                    ClassNode cn = new ClassNode();
                    new ClassReader(in.readAllBytes()).accept(cn, 0);
                    origByDist.put(e.getKey(), cn);
                } catch (Throwable t) {
                    // skip unreadable class
                }
            }
        }
        System.out.println("orig classes=" + origByDist.size());

        int classes = 0;
        int markers = 0;
        int named = 0;
        try (ZipFile zip = new ZipFile(distJar.toFile());
             BufferedWriter w = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            w.write("distClass\tdistMethod\torigClass\torigMethod\tordinal\tmarker\n");
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry z = en.nextElement();
                if (!z.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode dcn;
                try (var in = zip.getInputStream(z)) {
                    dcn = new ClassNode();
                    new ClassReader(in.readAllBytes()).accept(dcn, 0);
                } catch (Throwable t) {
                    continue;
                }
                String dname = dcn.name.replace('/', '.');
                ClassNode ocn = origByDist.get(dname);
                if (ocn == null) {
                    continue;
                }
                Map<String, String> origNameByDesc = new HashMap<>();
                for (MethodNode mn : ocn.methods) {
                    origNameByDesc.putIfAbsent(mn.desc, mn.name);
                }
                boolean any = false;
                for (MethodNode mn : dcn.methods) {
                    List<String> sites = new ArrayList<>();
                    for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                        if (ins instanceof LdcInsnNode ldc && ldc.cst instanceof String s
                                && s.startsWith("<enc:")) {
                            sites.add(s);
                        }
                    }
                    if (sites.isEmpty()) {
                        continue;
                    }
                    String origMethod = origNameByDesc.get(mn.desc);
                    if (origMethod == null) {
                        continue;
                    }
                    any = true;
                    for (int i = 0; i < sites.size(); i++) {
                        markers++;
                        named++;
                        w.write(dname + "\t" + mn.name + mn.desc + "\t"
                                + ocn.name.replace('/', '.') + "\t" + origMethod + "\t" + i + "\t"
                                + sites.get(i) + "\n");
                    }
                }
                if (any) {
                    classes++;
                }
            }
        }
        System.out.println("classes=" + classes + " markers=" + markers + " named=" + named);
        System.out.println("written: " + out.getFileName());
    }

    private PairForHook() {
    }
}
