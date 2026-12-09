import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.ClassWriter;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.FieldInsnNode;
import jdk.internal.org.objectweb.asm.tree.InsnList;
import jdk.internal.org.objectweb.asm.tree.InsnNode;
import jdk.internal.org.objectweb.asm.tree.LabelNode;
import jdk.internal.org.objectweb.asm.tree.LdcInsnNode;
import jdk.internal.org.objectweb.asm.tree.MethodInsnNode;
import jdk.internal.org.objectweb.asm.tree.MethodNode;
import jdk.internal.org.objectweb.asm.tree.TypeInsnNode;
import jdk.internal.org.objectweb.asm.tree.VarInsnNode;

import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import java.util.ArrayList;

/**
 * Wrap every string accessor and log the CALLER, not the accessor's own class.
 *
 * The accessors live in helper classes (rendering, utils); the strings that markers replaced belong
 * to whoever calls them. So each call records caller class, caller method, argument length and
 * plaintext: "RHH|callerClass|callerMethod|argLen|arg|text". The argument is the constant the jar
 * pushed in, so it identifies the marker without any class or method alignment.
 *
 * Only JDK types may be referenced: the client's loader cannot see the agent's classes.
 *
 *   -javaagent:sitehook.jar
 */
public final class SiteHook {

    public static void premain(String args, Instrumentation inst) {
        inst.addTransformer(new Hook(), false);
        System.out.println("# site hook armed (caller capture)");
    }

    public static void agentmain(String args, Instrumentation inst) {
        premain(args, inst);
    }

    private static final class Hook implements ClassFileTransformer {
        @Override
        public byte[] transform(ClassLoader loader, String name, Class<?> cls,
                                ProtectionDomain pd, byte[] bytes) {
            if (name == null || !name.startsWith("org/rusherhack/")) {
                return null;
            }
            try {
                ClassNode cn = new ClassNode();
                new ClassReader(bytes).accept(cn, 0);
                if ((cn.access & Opcodes.ACC_INTERFACE) != 0) {
                    return null;
                }
                boolean changed = false;
                for (MethodNode mn : new ArrayList<>(cn.methods)) {
                    if (wrap(cn, mn)) {
                        changed = true;
                    }
                }
                if (!changed) {
                    return null;
                }
                ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
                cn.accept(cw);
                return cw.toByteArray();
            } catch (Throwable t) {
                return null;
            }
        }
    }

    private static boolean wrap(ClassNode cn, MethodNode mn) {
        if ((mn.access & (Opcodes.ACC_ABSTRACT | Opcodes.ACC_NATIVE)) != 0) {
            return false;
        }
        boolean twoArgs = mn.desc.equals("(Ljava/lang/String;J)Ljava/lang/String;");
        boolean oneArg = mn.desc.equals("(Ljava/lang/String;)Ljava/lang/String;");
        if (!oneArg && !twoArgs) {
            return false;
        }
        boolean isStatic = (mn.access & Opcodes.ACC_STATIC) != 0;
        boolean isPrivate = (mn.access & Opcodes.ACC_PRIVATE) != 0;

        String original = mn.name;
        String hooked = original + "$hooked";
        mn.name = hooked;

        int argLocal = isStatic ? 0 : 1;
        int resVar = argLocal + 1 + (twoArgs ? 2 : 0);
        int steVar = resVar + 1;

        InsnList il = new InsnList();
        if (isStatic) {
            il.add(new VarInsnNode(Opcodes.ALOAD, 0));
            if (twoArgs) {
                il.add(new VarInsnNode(Opcodes.LLOAD, 1));
            }
            il.add(new MethodInsnNode(Opcodes.INVOKESTATIC, cn.name, hooked, mn.desc, false));
        } else {
            il.add(new VarInsnNode(Opcodes.ALOAD, 0));
            il.add(new VarInsnNode(Opcodes.ALOAD, 1));
            if (twoArgs) {
                il.add(new VarInsnNode(Opcodes.LLOAD, 2));
            }
            il.add(new MethodInsnNode(isPrivate ? Opcodes.INVOKESPECIAL : Opcodes.INVOKEVIRTUAL,
                    cn.name, hooked, mn.desc, false));
        }
        il.add(new VarInsnNode(Opcodes.ASTORE, resVar));

        // frame 0 is this wrapper; frame 1 is the caller whose string was decrypted
        il.add(new TypeInsnNode(Opcodes.NEW, "java/lang/Throwable"));
        il.add(new InsnNode(Opcodes.DUP));
        il.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, "java/lang/Throwable", "<init>", "()V", false));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/Throwable", "getStackTrace",
                "()[Ljava/lang/StackTraceElement;", false));
        il.add(new InsnNode(Opcodes.ICONST_1));
        il.add(new InsnNode(Opcodes.AALOAD));
        il.add(new VarInsnNode(Opcodes.ASTORE, steVar));

        il.add(new FieldInsnNode(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        il.add(new TypeInsnNode(Opcodes.NEW, "java/lang/StringBuilder"));
        il.add(new InsnNode(Opcodes.DUP));
        il.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false));
        il.add(new LdcInsnNode("RHH|"));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        il.add(new VarInsnNode(Opcodes.ALOAD, steVar));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StackTraceElement", "getClassName",
                "()Ljava/lang/String;", false));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        il.add(new LdcInsnNode("|"));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        il.add(new VarInsnNode(Opcodes.ALOAD, steVar));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StackTraceElement", "getMethodName",
                "()Ljava/lang/String;", false));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        il.add(new LdcInsnNode("|"));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        il.add(new VarInsnNode(Opcodes.ALOAD, argLocal));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/String", "length", "()I", false));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(I)Ljava/lang/StringBuilder;", false));
        il.add(new LdcInsnNode("|"));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        // the argument IS the constant the jar pushed in, so it identifies the marker directly
        il.add(new VarInsnNode(Opcodes.ALOAD, argLocal));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        il.add(new LdcInsnNode("|"));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        il.add(new VarInsnNode(Opcodes.ALOAD, resVar));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "append",
                "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/StringBuilder", "toString",
                "()Ljava/lang/String;", false));
        il.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream", "println",
                "(Ljava/lang/String;)V", false));
        il.add(new VarInsnNode(Opcodes.ALOAD, resVar));
        il.add(new InsnNode(Opcodes.ARETURN));

        MethodNode wrapper = new MethodNode(mn.access & ~(Opcodes.ACC_ABSTRACT | Opcodes.ACC_NATIVE),
                original, mn.desc, null, null);
        wrapper.instructions = il;
        wrapper.maxStack = 8;
        wrapper.maxLocals = steVar + 1;
        cn.methods.add(wrapper);
        return true;
    }

    private SiteHook() {
    }
}
