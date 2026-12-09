import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.FieldNode;
import jdk.internal.org.objectweb.asm.tree.MethodNode;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Structural signature per class: sorted static-ness + descriptors of every method, plus every
 * field's descriptor. Identifiers are excluded, so the same class matches across the renamed and
 * the original jar.
 *
 * Output TSV: class \t signature \t methodCount \t fieldCount
 */
public final class SigDump {

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        List<String> rows = new ArrayList<>();

        try (ZipFile zip = new ZipFile(jar.toFile())) {
            Enumeration<? extends ZipEntry> en = zip.entries();
            List<String> names = new ArrayList<>();
            while (en.hasMoreElements()) {
                String n = en.nextElement().getName();
                if (n.endsWith(".class")) {
                    names.add(n);
                }
            }
            names.sort(String::compareTo);

            for (String entry : names) {
                byte[] bytes;
                try (var in = zip.getInputStream(zip.getEntry(entry))) {
                    bytes = in.readAllBytes();
                }
                ClassNode cn = new ClassNode();
                try {
                    new ClassReader(bytes).accept(cn, 0);
                } catch (Throwable t) {
                    continue;
                }
                if ((cn.access & Opcodes.ACC_MODULE) != 0) {
                    continue;
                }
                List<String> parts = new ArrayList<>();
                for (MethodNode mn : cn.methods) {
                    boolean st = (mn.access & Opcodes.ACC_STATIC) != 0;
                    parts.add((st ? "s" : "i") + mn.desc);
                }
                for (FieldNode fn : cn.fields) {
                    boolean st = (fn.access & Opcodes.ACC_STATIC) != 0;
                    parts.add((st ? "S" : "I") + fn.desc);
                }
                Collections.sort(parts);
                String joined = String.join(",", parts);
                String sig = md5(joined);
                rows.add(cn.name.replace('/', '.') + "\t" + sig + "\t" + cn.methods.size()
                        + "\t" + cn.fields.size());
            }
        }

        Files.write(out, rows, StandardCharsets.UTF_8);
        System.out.println("classes=" + rows.size());
    }

    private static String md5(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] d = md.digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < 12; i++) {
                b.append(String.format("%02x", d[i]));
            }
            return b.toString();
        } catch (Exception e) {
            return Integer.toHexString(s.hashCode());
        }
    }

    private SigDump() {
    }
}
