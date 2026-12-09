import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.IntInsnNode;
import jdk.internal.org.objectweb.asm.tree.InvokeDynamicInsnNode;
import jdk.internal.org.objectweb.asm.tree.LdcInsnNode;
import jdk.internal.org.objectweb.asm.tree.MethodNode;
import jdk.internal.org.objectweb.asm.tree.VarInsnNode;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Ordered sites and marker literals per method, from the dist jar.
 *
 * The renamer replaced decryptor ciphertexts with "<enc:HEX>" string constants but left each
 * site's (n, K) in place, so a marker and its site sit in the same method and can be paired by
 * order. Class identity is recovered separately by fingerprinting the (n, K) set against the
 * original jar.
 *
 * Output TSV: class \t method \t index \t SITE|MARK \t n \t K \t marker
 */
public final class EncSites {

    private static final Pattern MARK = Pattern.compile("<enc:([0-9a-fA-F]+)>");

    private static long intPush(AbstractInsnNode n) {
        if (n instanceof IntInsnNode iin && iin.getOpcode() != Opcodes.NEWARRAY) {
            return iin.operand;
        }
        if (n instanceof LdcInsnNode ldc && ldc.cst instanceof Integer i) {
            return i;
        }
        return Long.MIN_VALUE;
    }

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        List<String> rows = new ArrayList<>();
        int sites = 0;
        int marks = 0;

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
                String binary = cn.name.replace('/', '.');

                for (MethodNode mn : cn.methods) {
                    List<String> methodRows = new ArrayList<>();
                    int siteIdx = 0;
                    int markIdx = 0;
                    AbstractInsnNode[] ins = mn.instructions.toArray();
                    for (int i = 0; i < ins.length; i++) {
                        AbstractInsnNode cur = ins[i];
                        if (cur instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                            if (MARK.matcher(s).matches()) {
                                markIdx++;
                                methodRows.add(binary + "\t" + mn.name + mn.desc + "\tM" + markIdx
                                        + "\tMARK\t0\t0\t" + s);
                                marks++;
                            }
                            continue;
                        }
                        if (!(cur instanceof InvokeDynamicInsnNode indy)) {
                            continue;
                        }
                        if (!indy.desc.equals("(IJ)Ljava/lang/String;")) {
                            continue;
                        }
                        AbstractInsnNode p1 = cur.getPrevious();
                        AbstractInsnNode p2 = p1 == null ? null : p1.getPrevious();
                        AbstractInsnNode p3 = p2 == null ? null : p2.getPrevious();
                        AbstractInsnNode p4 = p3 == null ? null : p3.getPrevious();
                        if (p1 == null || p2 == null || p3 == null || p4 == null) {
                            continue;
                        }
                        if (p1.getOpcode() != Opcodes.LXOR) {
                            continue;
                        }
                        if (!(p2 instanceof VarInsnNode ld) || ld.getOpcode() != Opcodes.LLOAD) {
                            continue;
                        }
                        if (!(p3 instanceof LdcInsnNode kl) || !(kl.cst instanceof Long)) {
                            continue;
                        }
                        long n = intPush(p4);
                        if (n == Long.MIN_VALUE) {
                            continue;
                        }
                        siteIdx++;
                        methodRows.add(binary + "\t" + mn.name + mn.desc + "\tS" + siteIdx
                                + "\tSITE\t" + n + "\t" + kl.cst + "\t");
                        sites++;
                    }
                    rows.addAll(methodRows);
                }
            }
        }

        Files.write(out, rows, StandardCharsets.UTF_8);
        System.out.println("sites=" + sites + " markers=" + marks + " rows=" + rows.size());
    }

    private EncSites() {
    }
}
