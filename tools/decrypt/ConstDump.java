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
 * Dumps every `ldc2_w` long in the jar together with the class and method it sits in.
 *
 * Used to answer one question about the sites the resolver could not name: is the key even in the
 * jar we scanned? A key that is absent came from a different build of the class, and no amount of
 * resolver work will find it.
 *
 * Output TSV: class \t method \t desc \t long
 *
 * Args: jar  out.tsv
 */
public final class ConstDump {
    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        List<String> rows = new ArrayList<>();
        try (ZipFile zip = new ZipFile(jar.toFile())) {
            Enumeration<? extends ZipEntry> en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) continue;
                String name = e.getName().substring(0, e.getName().length() - 6).replace('/', '.');
                ClassNode cn = new ClassNode();
                try (var in = zip.getInputStream(e)) {
                    new ClassReader(in.readAllBytes()).accept(cn, 0);
                } catch (Throwable t) {
                    continue;
                }
                for (MethodNode mn : cn.methods) {
                    for (AbstractInsnNode cur : mn.instructions.toArray()) {
                        if (cur instanceof LdcInsnNode ld && ld.cst instanceof Long v) {
                            rows.add(name + "\t" + mn.name + "\t" + mn.desc + "\t" + v);
                        } else if (cur instanceof FieldInsnNode f
                                && (f.getOpcode() == Opcodes.GETSTATIC || f.getOpcode() == Opcodes.PUTSTATIC)
                                && f.desc.equals("J")) {
                            // recorded so a seed field reference can be paired with its method
                            rows.add(name + "\t" + mn.name + "\t" + mn.desc + "\tfield:" + f.owner + "." + f.name);
                        }
                    }
                }
            }
        }
        Files.write(out, rows, StandardCharsets.UTF_8);
        System.out.println("rows=" + rows.size());
    }
}
