import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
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
 * Decode <enc:HEX> markers with the dist jar's own accessor, offline.
 *
 * The accessor is a pure character cipher (length -> new char[] -> charAt loop -> new String), with
 * its key taken from a static seed field XORed with a constant in the method prologue. That means a
 * marker can be decoded without the game: load the class, call its static (String)String, and the
 * plaintext comes out.
 *
 *   java MarkerProbe <jar> <marker> [<marker> ...] <cp entry>...
 */
public final class MarkerProbe {

    public static void main(String[] args) throws Exception {
        String jar = args[0];
        List<String> markers = new ArrayList<>();
        int i = 1;
        while (i < args.length && args[i].startsWith("<enc:")) {
            markers.add(args[i]);
            i++;
        }
        List<URL> urls = new ArrayList<>();
        urls.add(Paths.get(jar).toUri().toURL());
        for (; i < args.length; i++) {
            urls.add(Paths.get(args[i]).toUri().toURL());
        }
        URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]),
                ClassLoader.getPlatformClassLoader());

        List<String> names = new ArrayList<>();
        try (ZipFile zip = new ZipFile(new File(jar))) {
            Enumeration<? extends ZipEntry> en = zip.entries();
            while (en.hasMoreElements()) {
                String n = en.nextElement().getName();
                if (n.endsWith(".class") && !n.contains("$")) {
                    names.add(n.replace('/', '.').substring(0, n.length() - 6));
                }
            }
        }
        System.out.println("classes to try: " + names.size() + "  markers: " + markers.size());

        int tried = 0;
        int hits = 0;
        for (String name : names) {
            List<Method> methods = new ArrayList<>();
            try {
                Class<?> c = Class.forName(name, false, loader);
                for (Method m : c.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (Modifier.isStatic(m.getModifiers()) && p.length == 1 && p[0] == String.class
                            && m.getReturnType() == String.class) {
                        m.setAccessible(true);
                        methods.add(m);
                    }
                }
            } catch (Throwable t) {
                continue;
            }
            if (methods.isEmpty()) {
                continue;
            }
            for (Method m : methods) {
                for (String marker : markers) {
                    tried++;
                    String out = call(m, marker);
                    if (out != null && !out.equals(marker) && looksReal(out)) {
                        System.out.println("HIT " + name + "." + m.getName() + " " + marker
                                + " -> " + esc(out));
                        hits++;
                    }
                }
            }
        }
        System.out.println("attempts=" + tried + " hits=" + hits);
    }

    private static String call(Method m, String marker) {
        try {
            Object r = m.invoke(null, marker);
            return (r instanceof String) ? (String) r : null;
        } catch (Throwable t) {
            return null;
        }
    }

    private static boolean looksReal(String s) {
        if (s.length() < 3 || s.length() > 200) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < 0x20 || ch > 0x7E) {
                return false;
            }
        }
        int letters = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetter(s.charAt(i))) {
                letters++;
            }
        }
        if (letters < s.length() * 0.5) {
            return false;
        }
        return s.matches(".*[A-Za-z]{2,} [A-Za-z0-9'(),.:;%\\-]+.*")
                || s.matches("[A-Z][A-Z0-9_]{2,}")
                || s.matches("[a-z][a-z0-9_.]{3,}");
    }

    private static String esc(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < Math.min(s.length(), 120); i++) {
            char ch = s.charAt(i);
            b.append(ch >= 0x20 && ch < 0x7F ? ch : '.');
        }
        return b.toString();
    }

    private MarkerProbe() {
    }
}
