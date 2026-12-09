import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.FieldInsnNode;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Static half of the live string pass: every decryptor site with the exact per-method XOR constant.
 *
 *   l = seed ^ C        (prologue: getstatic <seed>:J; ldc2_w C; lxor; lstore <slot>)
 *   key = K ^ l         (site: sipush n; ldc2_w K; lload <slot>; lxor; invokedynamic (IJ)…)
 *
 * No class is loaded, so this works for the licence-gated classes whose offline seed is wrong:
 * the live agent supplies the real seed and forms key = K ^ (seed ^ C).
 *
 * Output TSV: class \t n \t K \t C \t seedOwner \t seedName \t methodDesc#ordinal
 */
public final class ZkmCSites {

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
        int classes = 0;
        int sites = 0;
        int withC = 0;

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
                classes++;
                String binary = cn.name.replace('/', '.');

                for (MethodNode mn : cn.methods) {
                    Map<Integer, Long> slotC = new HashMap<>();
                    Map<Integer, String[]> slotSeed = new HashMap<>();
                    int ordinal = 0;
                    AbstractInsnNode[] ins = mn.instructions.toArray();
                    for (int i = 0; i < ins.length; i++) {
                        AbstractInsnNode cur = ins[i];
                        if (cur instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC
                                && f.desc.equals("J") && i + 3 < ins.length
                                && ins[i + 1] instanceof LdcInsnNode ldc && ldc.cst instanceof Long
                                && ins[i + 2].getOpcode() == Opcodes.LXOR
                                && ins[i + 3] instanceof VarInsnNode st
                                && st.getOpcode() == Opcodes.LSTORE) {
                            slotC.put(st.var, (Long) ldc.cst);
                            slotSeed.put(st.var, new String[]{f.owner, f.name});
                        }
                        if (!(cur instanceof InvokeDynamicInsnNode indy)) {
                            continue;
                        }
                        ordinal++;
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
                        Long c = slotC.get(ld.var);
                        String[] seed = slotSeed.get(ld.var);
                        sites++;
                        if (c == null) {
                            continue;
                        }
                        withC++;
                        rows.add(binary + "\t" + n + "\t" + kl.cst + "\t" + c + "\t"
                                + (seed == null ? "" : seed[0]) + "\t"
                                + (seed == null ? "" : seed[1]) + "\t"
                                + mn.name + mn.desc + "#" + ordinal);
                    }
                }
            }
        }

        Files.write(out, rows, StandardCharsets.UTF_8);
        System.out.println("classes=" + classes + " sites=" + sites + " withC=" + withC
                + " rows=" + rows.size());
    }

    private ZkmCSites() {
    }
}
