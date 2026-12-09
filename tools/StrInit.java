import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Initialise one RusherHack class and dump every static String / String[] it holds.
 *
 * The point is not to run the client: it is to find out how far <clinit> gets outside the
 * game, and whether the ZKM string tables are filled before it dies. Partially filled
 * tables are dumped too, which is what the <enc:> sites need.
 *
 *   java -cp tools/decrypt/classes StrInit <jar> <binary.ClassName> <cp entry>...
 */
public final class StrInit {

    public static void main(String[] args) throws Exception {
        String jar = args[0];
        String className = args[1];
        List<URL> urls = new ArrayList<>();
        urls.add(Paths.get(jar).toUri().toURL());
        for (int i = 2; i < args.length; i++) {
            urls.add(Paths.get(args[i]).toUri().toURL());
        }
        URLClassLoader cl = new URLClassLoader(urls.toArray(new URL[0]),
                StrInit.class.getClassLoader());

        Class<?> loaded;
        boolean ok = false;
        try {
            loaded = Class.forName(className, true, cl);
            ok = true;
            System.out.println("INIT OK " + className);
        } catch (Throwable t) {
            System.out.println("INIT FAIL " + t);
            Throwable root = t;
            int depth = 0;
            while (root.getCause() != null && depth++ < 6) {
                root = root.getCause();
            }
            System.out.println("  root: " + root);
            StackTraceElement[] st = root.getStackTrace();
            for (int i = 0; i < Math.min(8, st.length); i++) {
                System.out.println("   at " + st[i]);
            }
            loaded = Class.forName(className, false, cl);
        }

        int strings = 0;
        int arrays = 0;
        int printable = 0;
        for (Field f : loaded.getDeclaredFields()) {
            if (!Modifier.isStatic(f.getModifiers())) {
                continue;
            }
            f.setAccessible(true);
            Object v;
            try {
                v = f.get(null);
            } catch (Throwable t) {
                continue;
            }
            if (v instanceof String) {
                strings++;
                String s = (String) v;
                if (isText(s)) {
                    printable++;
                    System.out.println("S " + f.getName() + " = " + esc(s));
                }
            } else if (v instanceof String[]) {
                arrays++;
                String[] arr = (String[]) v;
                int nonNull = 0;
                int text = 0;
                StringBuilder head = new StringBuilder();
                for (int i = 0; i < arr.length; i++) {
                    String s = arr[i];
                    if (s == null) {
                        continue;
                    }
                    nonNull++;
                    if (isText(s)) {
                        text++;
                        printable++;
                        if (head.length() < 300) {
                            head.append(i).append('=').append(esc(s)).append(' ');
                        }
                    }
                }
                System.out.println("A " + f.getName() + " len=" + arr.length
                        + " nonNull=" + nonNull + " text=" + text + " | " + head);
            }
        }
        System.out.println("SUMMARY initOk=" + ok + " stringFields=" + strings
                + " arrays=" + arrays + " printableValues=" + printable);
    }

    private static boolean isText(String s) {
        if (s.isEmpty()) {
            return false;
        }
        int good = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 0x20 && c < 0x7F) {
                good++;
            }
        }
        return good >= s.length() * 0.95 && s.length() >= 2;
    }

    private static String esc(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < Math.min(s.length(), 60); i++) {
            char c = s.charAt(i);
            if (c >= 0x20 && c < 0x7F) {
                b.append(c);
            } else {
                b.append(String.format("\\u%04x", (int) c));
            }
        }
        return b.toString();
    }

    private StrInit() {
    }
}
