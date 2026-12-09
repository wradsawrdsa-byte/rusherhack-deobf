import jdk.internal.org.objectweb.asm.ClassReader;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Every String constant in the jar that is NOT printable ASCII -- the values a decompiler cannot
 * render and whose placeholders are the <enc:HEX> markers.
 *
 * Output TSV: class \t constantIndex \t escapedValue
 */
public final class EncConst {

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        List<String> rows = new ArrayList<>();
        int classes = 0;
        int printed = 0;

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
                ClassReader cr;
                try {
                    cr = new ClassReader(bytes);
                } catch (Throwable t) {
                    continue;
                }
                String cls = cr.getClassName().replace('/', '.');
                classes++;
                char[] buf = new char[cr.getMaxStringLength() + 16];
                int n = cr.getItemCount();
                for (int i = 1; i < n; i++) {
                    Object c;
                    try {
                        c = cr.readConst(i, buf);
                    } catch (Throwable t) {
                        continue;
                    }
                    if (!(c instanceof String s) || s.isEmpty()) {
                        continue;
                    }
                    if (isPrintable(s)) {
                        continue;
                    }
                    rows.add(cls + "\t" + i + "\t" + esc(s));
                    printed++;
                }
            }
        }

        Files.write(out, rows, StandardCharsets.UTF_8);
        System.out.println("classes=" + classes + " nonPrintableStrings=" + printed);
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

    private static String esc(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < Math.min(s.length(), 240); i++) {
            char ch = s.charAt(i);
            if (ch == '\t') {
                b.append("\\t");
            } else if (ch >= 0x20 && ch < 0x7F) {
                b.append(ch);
            } else {
                b.append(String.format("\\u%04x", (int) ch));
            }
        }
        return b.toString();
    }

    private EncConst() {
    }
}
