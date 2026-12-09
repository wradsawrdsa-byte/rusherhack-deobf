import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.LdcInsnNode;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Every string constant of every class, escaped, so a single-byte XOR scan can run in Python.
 *
 * Output TSV: class \t length \t \\uXXXX-escaped value
 */
public final class DumpConsts {

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        int classes = 0;
        int consts = 0;
        try (ZipFile zip = new ZipFile(jar.toFile());
             BufferedWriter w = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            Enumeration<? extends ZipEntry> en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode cn = new ClassNode();
                try (var in = zip.getInputStream(e)) {
                    new ClassReader(in.readAllBytes()).accept(cn, 0);
                } catch (Throwable t) {
                    continue;
                }
                classes++;
                String cls = cn.name.replace('/', '.');
                Set<String> set = new LinkedHashSet<>();
                for (var mn : cn.methods) {
                    for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                        if (ins instanceof LdcInsnNode ldc && ldc.cst instanceof String s
                                && s.length() >= 3 && !s.startsWith("<enc:")) {
                            set.add(s);
                        }
                    }
                }
                for (String s : set) {
                    StringBuilder b = new StringBuilder();
                    for (int i = 0; i < s.length(); i++) {
                        b.append(String.format("\\u%04x", (int) s.charAt(i)));
                    }
                    w.write(cls + "\t" + s.length() + "\t" + b + "\n");
                    consts++;
                }
            }
        }
        System.out.println("classes=" + classes + " constants=" + consts);
    }

    private DumpConsts() {
    }
}
