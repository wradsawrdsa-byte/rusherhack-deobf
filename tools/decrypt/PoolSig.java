import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.AbstractInsnNode;
import jdk.internal.org.objectweb.asm.tree.ClassNode;
import jdk.internal.org.objectweb.asm.tree.LdcInsnNode;
import jdk.internal.org.objectweb.asm.tree.MethodNode;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Literal fingerprint: the string and numeric constants a class actually uses.
 *
 * Renaming changes identifiers and class references but not the literals in the code, so these
 * tokens are shared by the same class in the renamed and the original jar. A few strings were
 * replaced by the renamer's <enc:...> ids, which is why matching is by vote share rather than
 * exact equality.
 *
 * Output TSV: class \t token      (tokens: S:<string> | N:<number>)
 */
public final class PoolSig {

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
                Set<String> tokens = new LinkedHashSet<>();
                for (MethodNode mn : cn.methods) {
                    for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
                        if (!(ins instanceof LdcInsnNode ldc)) {
                            continue;
                        }
                        Object c = ldc.cst;
                        if (c instanceof String s) {
                            if (s.length() >= 3 && s.length() <= 80 && isPrintable(s)) {
                                tokens.add("S:" + s);
                            }
                        } else if (c instanceof Long || c instanceof Integer) {
                            tokens.add("N:" + c);
                        }
                    }
                }
                for (String t : tokens) {
                    rows.add(cls + "\t" + t);
                }
            }
        }

        Files.write(out, rows, StandardCharsets.UTF_8);
        System.out.println("pool tokens rows=" + rows.size());
    }

    private static boolean isPrintable(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < 0x20 || ch > 0x7E) {
                return false;
            }
        }
        return true;
    }

    private PoolSig() {
    }
}
