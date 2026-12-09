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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Match classes by their set of method descriptors, then map markers per method by site ordinal.
 *
 * Exact opcode equality fails because the noise instructions around each accessor differ between
 * builds, so this uses the descriptor set to identify the class and requires only that a method has
 * the same number of string sites in both jars.
 *
 *   java DescOrdinal <distJar> <candidateJar> <outTsv>
 */
public final class DescOrdinal {

    public static void main(String[] args) throws Exception {
        Path distJar = Paths.get(args[0]);
        Path candJar = Paths.get(args[1]);
        Path out = Paths.get(args[2]);

        Map<String, ClassNode> bySig = new HashMap<>();
        try (ZipFile zip = new ZipFile(candJar.toFile())) {
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode cn = read(zip, e);
                if (cn == null) {
                    continue;
                }
                bySig.putIfAbsent(sig(cn), cn);
            }
        }
        System.out.println("candidate signature keys=" + bySig.size());

        int distClasses = 0;
        int matchedClasses = 0;
        int marked = 0;
        int mapped = 0;
        int readable = 0;
        try (ZipFile zip = new ZipFile(distJar.toFile());
             BufferedWriter w = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            w.write("distClass\torigClass\tmethod\tmarker\tplaintext\n");
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode dcn = read(zip, e);
                if (dcn == null || !hasMarker(dcn)) {
                    continue;
                }
                distClasses++;
                ClassNode ocn = bySig.get(sig(dcn));
                if (ocn == null) {
                    continue;
                }
                matchedClasses++;
                Map<String, MethodNode> oByName = new TreeMap<>();
                for (MethodNode mn : ocn.methods) {
                    oByName.put(mn.name + mn.desc, mn);
                }
                for (MethodNode mn : dcn.methods) {
                    MethodNode om = oByName.get(mn.name + mn.desc);
                    if (om == null) {
                        continue;
                    }
                    List<String> ds = sites(mn);
                    List<String> os = sites(om);
                    if (ds.size() != os.size()) {
                        continue;
                    }
                    for (int i = 0; i < ds.size(); i++) {
                        if (!ds.get(i).startsWith("<enc:")) {
                            continue;
                        }
                        marked++;
                        String p = os.get(i);
                        mapped++;
                        if (readable(p)) {
                            readable++;
                        }
                        w.write(dcn.name.replace('/', '.') + "\t" + ocn.name.replace('/', '.')
                                + "\t" + mn.name + mn.desc + "\t" + ds.get(i) + "\t" + p + "\n");
                    }
                }
            }
        }
        System.out.println("distClasses=" + distClasses + " matched=" + matchedClasses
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

    private static String sig(ClassNode cn) {
        List<String> descs = new ArrayList<>();
        for (MethodNode mn : cn.methods) {
            descs.add(mn.name + mn.desc);
        }
        Collections.sort(descs);
        return String.join(";", descs);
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

    private DescOrdinal() {
    }
}
