import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.MethodNode;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Per-method body fingerprint: the opcode sequence plus the method descriptor.
 *
 * Identifiers and string constants are excluded, so the same method hashes the same in the renamed
 * jar and in the original -- which is what lets a class be identified when its whole-class
 * signature differs (the renamer replaced some string constants, and field layout can change).
 *
 * Output TSV: class \t methodHash
 */
public final class BodySig {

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
                String cls = cn.name.replace('/', '.');
                for (MethodNode mn : cn.methods) {
                    StringBuilder sb = new StringBuilder(mn.desc);
                    for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                        int op = ins.getOpcode();
                        if (op < 0) {
                            continue;
                        }
                        sb.append((char) (op + 1));
                    }
                    rows.add(cls + "\t" + md5(sb.toString()));
                }
            }
        }

        Files.write(out, rows, StandardCharsets.UTF_8);
        System.out.println("class-method rows=" + rows.size());
    }

    private static String md5(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] d = md.digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < 10; i++) {
                b.append(String.format("%02x", d[i]));
            }
            return b.toString();
        } catch (Exception e) {
            return Integer.toHexString(s.hashCode());
        }
    }

    private BodySig() {
    }
}
