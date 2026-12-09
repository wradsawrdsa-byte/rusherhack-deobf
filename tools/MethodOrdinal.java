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
 * Map markers to plaintexts by their position among a method's string constants.
 *
 * Methods are matched by descriptor inside a class pair taken from the trusted pair file, and a
 * marker at string-constant index i takes the readable jar's constant i. That is the shape the
 * evidence shows: the constructor holds "Scale" then a marker where the readable jar holds "Scale"
 * then the setting's description.
 *
 *   java MethodOrdinal <distJar> <origJar> <pairTsv> <outTsv>
 */
public final class MethodOrdinal {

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
                ClassNode cn = read(zip, z);
                if (cn != null) {
                    origByDist.put(e.getKey(), cn);
                }
            }
        }
        System.out.println("orig classes resolved=" + origByDist.size());

        int classes = 0;
        int methodsPaired = 0;
        int marked = 0;
        int mapped = 0;
        int readable = 0;
        try (ZipFile zip = new ZipFile(distJar.toFile());
             BufferedWriter w = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            w.write("distClass\torigClass\tmethod\tmarker\tplaintext\n");
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry z = en.nextElement();
                if (!z.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode dcn = read(zip, z);
                if (dcn == null) {
                    continue;
                }
                String dname = dcn.name.replace('/', '.');
                ClassNode ocn = origByDist.get(dname);
                if (ocn == null || !hasMarker(dcn)) {
                    continue;
                }
                classes++;
                Map<String, MethodNode> byDesc = new HashMap<>();
                Map<String, Integer> dupes = new HashMap<>();
                for (MethodNode mn : ocn.methods) {
                    if (byDesc.put(mn.desc, mn) != null) {
                        dupes.merge(mn.desc, 1, Integer::sum);
                    }
                }
                for (MethodNode mn : dcn.methods) {
                    MethodNode om = byDesc.get(mn.desc);
                    if (om == null || dupes.containsKey(mn.desc)) {
                        continue;
                    }
                    methodsPaired++;
                    List<String> ds = sites(mn);
                    List<String> os = sites(om);
                    for (int i = 0; i < ds.size(); i++) {
                        if (!ds.get(i).startsWith("<enc:")) {
                            continue;
                        }
                        marked++;
                        if (i >= os.size()) {
                            continue;
                        }
                        String p = os.get(i);
                        if (p.startsWith("<enc:")) {
                            continue;
                        }
                        mapped++;
                        if (readable(p)) {
                            readable++;
                        }
                        w.write(dname + "\t" + ocn.name.replace('/', '.') + "\t" + mn.name + mn.desc
                                + "\t" + ds.get(i) + "\t" + p + "\n");
                    }
                }
            }
        }
        System.out.println("classes=" + classes + " methodsPaired=" + methodsPaired
                + " markers=" + marked + " mapped=" + mapped + " readable=" + readable);
        System.out.println("written: " + out.getFileName());
    }

    private static ClassNode read(ZipFile zip, ZipEntry e) {
        try (var in = zip.getInputStream(e)) {
            ClassNode cn = new ClassNode();
            new ClassReader(in.readAllBytes()).accept(cn, 0);
            return cn;
        } catch (Throwable t) {
            return null;
        }
    }

    private static List<String> sites(MethodNode mn) {
        List<String> out = new ArrayList<>();
        for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
            if (ins instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                out.add(s);
            }
        }
        return out;
    }

    private static boolean hasMarker(ClassNode cn) {
        for (MethodNode mn : cn.methods) {
            for (String s : sites(mn)) {
                if (s.startsWith("<enc:")) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean readable(String s) {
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

    private MethodOrdinal() {
    }
}
