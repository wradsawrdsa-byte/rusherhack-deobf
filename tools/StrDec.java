import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Call a class's own ZKM string decryptor with keys taken from a call site.
 *
 *   long l = c ^ C;   ...   K ^ l   passed to (int,long)String
 *
 * Sweeps the index over the whole plausible table range and prints anything that looks like
 * text, plus the raw output at the indexes the jar-side resolver reported (they are large,
 * e.g. 28286, so a small sweep is useless).
 *
 *   java StrDec <jar> <fqn> <K> <C> [<K> <C> ...] <cp entry>...
 */
public final class StrDec {

    private static final int MAX_N = 70000;
    private static final int[] RAW_PROBES = {28286, 5127, 0, 1, 2, 3};

    public static void main(String[] args) throws Exception {
        String jar = args[0];
        String fqn = args[1];
        List<long[]> sites = new ArrayList<>();
        int i = 2;
        while (i + 1 < args.length && args[i].startsWith("0x")) {
            sites.add(new long[]{Long.decode(args[i]), Long.decode(args[i + 1])});
            i += 2;
        }
        List<URL> urls = new ArrayList<>();
        urls.add(Paths.get(jar).toUri().toURL());
        for (; i < args.length; i++) {
            urls.add(Paths.get(args[i]).toUri().toURL());
        }
        URLClassLoader cl = new URLClassLoader(urls.toArray(new URL[0]),
                StrDec.class.getClassLoader());
        Class<?> c = Class.forName(fqn, true, cl);
        System.out.println("INIT OK " + fqn);

        List<Long> seeds = new ArrayList<>();
        for (Field f : c.getDeclaredFields()) {
            if (!Modifier.isStatic(f.getModifiers()) || f.getType() != long.class) {
                continue;
            }
            f.setAccessible(true);
            long v = f.getLong(null);
            seeds.add(v);
            System.out.println("seed " + f.getName() + " = 0x" + Long.toHexString(v));
        }

        List<Method> helpers = new ArrayList<>();
        for (Method m : c.getDeclaredMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (Modifier.isStatic(m.getModifiers()) && p.length == 2 && p[0] == int.class
                    && p[1] == long.class && m.getReturnType() == String.class) {
                m.setAccessible(true);
                helpers.add(m);
            }
        }
        System.out.println("helpers(int,long)String: " + helpers.size());

        for (long[] site : sites) {
            long K = site[0], C = site[1];
            System.out.println("--- K=0x" + Long.toHexString(K) + " C=0x" + Long.toHexString(C));
            for (long seed : seeds) {
                long[][] kinds = {
                        {seed ^ C, 1}, {seed, 2}, {seed ^ K, 3}, {seed ^ K ^ C, 4}, {K ^ C, 5},
                        {K, 6}, {seed ^ (K + C), 7},
                };
                for (long[] kk : kinds) {
                    long key = kk[0];
                    int kind = (int) kk[1];
                    for (Method m : helpers) {
                        for (int n : RAW_PROBES) {
                            String s = call(m, n, key);
                            if (s != null) {
                                System.out.println("   raw kind=" + kind + " n=" + n
                                        + " -> \"" + esc(s) + "\"");
                            }
                        }
                        int hits = 0;
                        for (int n = 0; n < MAX_N && hits < 6; n++) {
                            String s = call(m, n, key);
                            if (s != null && isText(s)) {
                                System.out.println("   HIT kind=" + kind + " n=" + n
                                        + " -> " + esc(s));
                                hits++;
                            }
                        }
                    }
                }
            }
        }
        System.out.println("done");
    }

    private static String call(Method m, int n, long key) {
        try {
            Object r = m.invoke(null, n, key);
            return (r instanceof String) ? (String) r : null;
        } catch (Throwable t) {
            return null;
        }
    }

    private static boolean isText(String s) {
        if (s.length() < 3) {
            return false;
        }
        int good = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if ((ch >= 0x20 && ch < 0x7F) || ch == '\n' || ch == '\t') {
                good++;
            }
        }
        return good >= s.length() * 0.95;
    }

    private static String esc(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < Math.min(s.length(), 70); i++) {
            char ch = s.charAt(i);
            if (ch >= 0x20 && ch < 0x7F) {
                b.append(ch);
            } else {
                b.append(String.format("\\u%04x", (int) ch));
            }
        }
        return b.toString();
    }

    private StrDec() {
    }
}
