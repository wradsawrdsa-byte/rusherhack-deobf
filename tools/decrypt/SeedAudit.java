import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Reports why long seeds in `<clinit>` blocks cannot be folded to a constant.
 *
 * Walks every `<clinit>`, simulates the stack the same way the resolver's evaluator does, and
 * records the first instruction that made the value unknowable, grouped by opcode. The histogram
 * is what decides which operations are worth implementing.
 *
 * Args: jar  out.tsv
 */
public final class SeedAudit {

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        Map<String, Integer> blockers = new TreeMap<>();
        Map<String, Integer> folded = new TreeMap<>();
        int fields = 0, ok = 0;
        List<String> samples = new ArrayList<>();

        try (ZipFile zip = new ZipFile(jar.toFile())) {
            Enumeration<? extends ZipEntry> en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) continue;
                ClassNode cn = new ClassNode();
                try (var in = zip.getInputStream(e)) {
                    new ClassReader(in.readAllBytes()).accept(cn, 0);
                } catch (Throwable t) {
                    continue;
                }
                for (MethodNode mn : cn.methods) {
                    if (!mn.name.equals("<clinit>")) continue;
                    Deque<Object> stack = new ArrayDeque<>();
                    for (AbstractInsnNode cur : mn.instructions.toArray()) {
                        Object pushed = step(cur, stack);
                        if (pushed instanceof String blocker) {
                            // a PUTSTATIC we could not fold
                        }
                        if (cur instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC
                                && f.desc.equals("J")) {
                            fields++;
                            Object top = stack.peek();
                            if (top instanceof Long) {
                                ok++;
                                folded.merge(name(cur), 1, Integer::sum);
                            } else {
                                String why = top instanceof String s ? s : "unknown";
                                blockers.merge(why, 1, Integer::sum);
                                if (samples.size() < 40)
                                    samples.add(f.owner + "." + f.name + "  <- " + why);
                            }
                        }
                    }
                }
            }
        }
        List<String> lines = new ArrayList<>();
        lines.add("blocker\tcount");
        blockers.forEach((k, v) -> lines.add(k + "\t" + v));
        lines.add("");
        lines.add("folded=" + ok + " fields=" + fields);
        lines.addAll(samples);
        Files.write(out, lines, StandardCharsets.UTF_8);
        System.out.println("long fields=" + fields + " folded=" + ok);
        blockers.entrySet().stream().sorted((a, b) -> b.getValue() - a.getValue()).limit(15)
                .forEach(x -> System.out.println("  " + x.getValue() + "\t" + x.getKey()));
    }

    private static String name(AbstractInsnNode cur) {
        return "put";
    }

    /** Returns a blocker name when it poisons the stack, otherwise null. */
    private static Object step(AbstractInsnNode cur, Deque<Object> stack) {
        if (cur instanceof LdcInsnNode ld) {
            if (ld.cst instanceof Long v) stack.push(v);
            else if (ld.cst instanceof Integer v) stack.push((long) v);
            else if (ld.cst instanceof String s) stack.push("str:" + s);
            else stack.push("blocked:LDC " + ld.cst.getClass().getSimpleName());
            return null;
        }
        if (cur instanceof IntInsnNode ii) {
            stack.push((long) ii.operand);
            return null;
        }
        if (cur instanceof InsnNode op) {
            switch (op.getOpcode()) {
                case Opcodes.LXOR, Opcodes.LAND, Opcodes.LOR, Opcodes.LADD, Opcodes.LSUB,
                     Opcodes.LMUL, Opcodes.LSHL, Opcodes.LSHR, Opcodes.LUSHR -> {
                    Object b = stack.isEmpty() ? null : stack.pop();
                    Object a = stack.isEmpty() ? null : stack.pop();
                    if (a instanceof Long x && b instanceof Long y) {
                        stack.push(switch (op.getOpcode()) {
                            case Opcodes.LXOR -> x ^ y;
                            case Opcodes.LAND -> x & y;
                            case Opcodes.LOR -> x | y;
                            case Opcodes.LADD -> x + y;
                            case Opcodes.LSUB -> x - y;
                            case Opcodes.LMUL -> x * y;
                            case Opcodes.LSHL -> x << y;
                            case Opcodes.LSHR -> x >> y;
                            default -> x >>> y;
                        });
                    } else {
                        stack.push(blocker(a, b, "Lop@" + op.getOpcode()));
                    }
                }
                case Opcodes.LNEG -> {
                    Object a = stack.isEmpty() ? null : stack.pop();
                    stack.push(a instanceof Long x ? (Object) (-x) : blocker(a, null, "LNEG"));
                }
                case Opcodes.DUP2, Opcodes.DUP -> {
                    Object a = stack.isEmpty() ? null : stack.peek();
                    stack.push(a == null ? "blocked:DUP-empty" : a);
                }
                case Opcodes.POP2, Opcodes.POP -> {
                    if (!stack.isEmpty()) stack.pop();
                }
                case Opcodes.I2L, Opcodes.I2D, Opcodes.L2I, Opcodes.L2D -> {
                    Object a = stack.isEmpty() ? null : stack.pop();
                    if (a instanceof Long x) stack.push(op.getOpcode() == Opcodes.L2I ? (x & 0xFFFFFFFFL) : x);
                    else stack.push(blocker(a, null, "conv@" + op.getOpcode()));
                }
                case Opcodes.SWAP -> {
                    Object a = stack.isEmpty() ? null : stack.pop();
                    Object b = stack.isEmpty() ? null : stack.pop();
                    if (a == null || b == null) return null;
                    stack.push(a);
                    stack.push(b);
                }
                default -> {
                }
            }
            return null;
        }
        if (cur instanceof MethodInsnNode m) {
            Object a = stack.isEmpty() ? null : stack.pop();
            Object b = stack.isEmpty() ? null : stack.pop();
            if (m.owner.equals("java/lang/Long") && m.name.equals("parseLong")
                    && a instanceof String s && s.startsWith("str:")) {
                try {
                    stack.push(Long.parseLong(s.substring(4)));
                    return null;
                } catch (NumberFormatException ignored) {
                }
            }
            stack.push(blocker(b, a, "call:" + m.owner + "." + m.name));
            return null;
        }
        if (cur instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC) {
            stack.push("blocked:getstatic:" + f.owner + "." + f.name);
            return null;
        }
        if (cur instanceof TypeInsnNode || cur instanceof InvokeDynamicInsnNode
                || cur instanceof JumpInsnNode || cur instanceof VarInsnNode) {
            return null;
        }
        return null;
    }

    private static String blocker(Object a, Object b, String fallback) {
        if (a instanceof String s && s.startsWith("blocked:")) return s;
        if (b instanceof String s && s.startsWith("blocked:")) return s;
        return "blocked:" + fallback;
    }
}
