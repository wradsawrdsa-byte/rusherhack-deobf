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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Pair each marker with the ciphertext it replaced, using the site key as the pairing handle.
 *
 * Every string site sits next to a `ldc2_w <long>`; that key is the same in both jars, so it
 * identifies the site even when the surrounding noise or constant order differs. The readable jar's
 * constant at the paired site is the DES ciphertext, which the client's own accessor decrypts.
 *
 *   java AlignByKey <distJar> <origJar> <pairTsv> <outTsv>
 */
public final class AlignByKey {

    public static void main(String[] args) throws Exception {
        Path distJar = Paths.get(args[0]);
        Path origJar = Paths.get(args[1]);
        Path pairs = Paths.get(args[2]);
        Path out = Paths.get(args[3]);

        Map<String, String> distToOrig = new HashMap<>();
        for (String line : Files.readAllLines(pairs, StandardCharsets.UTF_8)) {
            String[] c = line.split("\t");
            if (c.length >= 2 && !c[0].startsWith("distClass")) {
                distToOrig.putIfAbsent(c[0], c[1]);
            }
        }

        Map<String, ClassNode> origByDist = new HashMap<>();
        try (ZipFile zip = new ZipFile(origJar.toFile())) {
            for (var e : distToOrig.entrySet()) {
                ZipEntry z = zip.getEntry(e.getValue().replace('.', '/') + ".class");
                if (z == null) {
                    continue;
                }
                ClassNode cn = read(zip, z);
                if (cn != null) {
                    origByDist.put(e.getKey(), cn);
                }
            }
        }
        System.out.println("orig classes resolved=" + origByDist.size());

        int classes = 0;
        int marked = 0;
        int paired = 0;
        try (ZipFile zip = new ZipFile(distJar.toFile());
             BufferedWriter w = Files.newBufferedWriter(out, StandardCharsets.UTF_8)) {
            w.write("distClass\torigClass\tmarker\tkeyHex\tcipherEsc\n");
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry z = en.nextElement();
                if (!z.getName().endsWith(".class")) {
                    continue;
                }
                ClassNode dcn = read(zip, z);
                if (dcn == null) {
                    continue;
                }
                String dname = dcn.name.replace('/', '.');
                ClassNode ocn = origByDist.get(dname);
                if (ocn == null) {
                    continue;
                }
                Map<Long, String> origByKey = new HashMap<>();
                for (MethodNode mn : ocn.methods) {
                    for (var site : sites(mn)) {
                        if (site.key != 0L) {
                            origByKey.putIfAbsent(site.key, site.value);
                        }
                    }
                }
                boolean any = false;
                for (MethodNode mn : dcn.methods) {
                    for (var site : sites(mn)) {
                        if (!site.value.startsWith("<enc:")) {
                            continue;
                        }
                        marked++;
                        any = true;
                        String cipher = origByKey.get(site.key);
                        if (cipher == null || cipher.startsWith("<enc:")) {
                            continue;
                        }
                        paired++;
                        w.write(dname + "\t" + ocn.name.replace('/', '.') + "\t" + site.value
                                + "\t" + Long.toHexString(site.key) + "\t" + esc(cipher) + "\n");
                    }
                }
                if (any) {
                    classes++;
                }
            }
        }
        System.out.println("classes=" + classes + " markers=" + marked + " paired=" + paired);
        System.out.println("written: " + out.getFileName());
    }

    private static final class Site {
        String value;
        long key;
    }

    private static List<Site> sites(MethodNode mn) {
        List<Site> out = new ArrayList<>();
        Site last = null;
        for (AbstractInsnNode ins = mn.instructions.getFirst(); ins != null; ins = ins.getNext()) {
            if (ins instanceof LdcInsnNode ldc) {
                if (ldc.cst instanceof String s) {
                    Site st = new Site();
                    st.value = s;
                    out.add(st);
                    last = st;
                } else if (ldc.cst instanceof Long lv && last != null && last.key == 0L) {
                    last.key = lv;
                }
            }
        }
        return out;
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

    private static String esc(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 0x20 && ch < 0x7F && ch != '\\') {
                b.append(ch);
            } else {
                b.append(String.format("\\u%04x", (int) ch));
            }
        }
        return b.toString();
    }

    private AlignByKey() {
    }
}
