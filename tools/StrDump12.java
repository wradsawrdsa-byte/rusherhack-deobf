import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * v12: force-load the seed owner before reading its seed.
 *
 * v11 fell back to the site class's own long fields when the seed owner had not been loaded yet,
 * and a licence-gated class's own field holds the wrong value. Here the owner is loaded through
 * the game loader first, so the site gets the seed its prologue actually reads.
 *
 *   mode=exact;list=<class\tn\tK\tC\tseedOwner\tseedName\tid>;out=<tsv>
 */
public final class StrDump12 {

    private static PrintWriter out;
    private static Instrumentation inst;
    private static ClassLoader loader;
    private static final Map<Class<?>, List<Field>> CACHE = new HashMap<>();

    public static void agentmain(String args, Instrumentation instrumentation) {
        inst = instrumentation;
        try {
            run(args);
        } catch (Throwable t) {
            say("FATAL " + t);
        }
    }

    private static void run(String args) throws Exception {
        String list = null;
        String outPath = "live_exact4.tsv";
        for (String part : (args == null ? "" : args).split(";")) {
            if (part.startsWith("list=")) {
                list = part.substring(5);
            } else if (part.startsWith("out=")) {
                outPath = part.substring(4);
            }
        }
        out = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(outPath, true), StandardCharsets.UTF_8), true);
        say("# start " + new Date());
        if (list == null) {
            say("# no list=");
            out.close();
            return;
        }
        Map<String, Class<?>> loaded = new HashMap<>();
        for (Class<?> c : inst.getAllLoadedClasses()) {
            loaded.put(c.getName(), c);
            if (loader == null && c.getName().startsWith("org.rusherhack.") && c.getClassLoader() != null) {
                loader = c.getClassLoader();
            }
        }
        say("# loaded=" + loaded.size() + " loader=" + loader);

        int rows = 0;
        int noClass = 0;
        int noHelper = 0;
        int decoded = 0;
        int strong = 0;
        int ownerLoads = 0;
        int ownerUsed = 0;
        Map<String, Integer> perClass = new HashMap<>();

        for (String line : Files.readAllLines(Paths.get(list), StandardCharsets.UTF_8)) {
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] f = line.split("\t");
            if (f.length < 4) {
                continue;
            }
            rows++;
            Class<?> c = loaded.get(f[0]);
            if (c == null) {
                noClass++;
                continue;
            }
            int n;
            long K;
            long C;
            try {
                n = Integer.decode(f[1]);
                K = Long.decode(f[2]);
                C = Long.decode(f[3]);
            } catch (NumberFormatException e) {
                continue;
            }

            List<Long> seeds = new ArrayList<>();
            if (f.length > 5 && !f[5].isEmpty()) {
                String ownerName = f[4].replace('/', '.');
                Class<?> owner = loaded.get(ownerName);
                if (owner == null && loader != null) {
                    try {
                        owner = Class.forName(ownerName, true, loader);
                        loaded.put(ownerName, owner);
                        ownerLoads++;
                    } catch (Throwable t) {
                        // owner genuinely unavailable
                    }
                }
                if (owner != null) {
                    try {
                        Field sf = owner.getDeclaredField(f[5]);
                        sf.setAccessible(true);
                        if (sf.getType() == long.class) {
                            seeds.add(sf.getLong(null));
                            ownerUsed++;
                        }
                    } catch (Throwable t) {
                        // field not there
                    }
                }
            }
            try {
                for (Field fl : c.getDeclaredFields()) {
                    if (Modifier.isStatic(fl.getModifiers()) && fl.getType() == long.class) {
                        fl.setAccessible(true);
                        long v = fl.getLong(null);
                        if (!seeds.contains(v)) {
                            seeds.add(v);
                        }
                    }
                }
            } catch (Throwable t) {
                // keep what we have
            }

            List<Method> helpers = new ArrayList<>();
            try {
                for (Method m : c.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (Modifier.isStatic(m.getModifiers()) && p.length == 2 && p[0] == int.class
                            && p[1] == long.class && m.getReturnType() == String.class) {
                        m.setAccessible(true);
                        helpers.add(m);
                    }
                }
            } catch (Throwable t) {
                continue;
            }
            if (helpers.isEmpty()) {
                noHelper++;
                continue;
            }

            List<Field> caches = cachesOf(c);
            String best = null;
            int bestScore = -1;
            long bestSeed = 0;
            for (long seed : seeds) {
                long key = K ^ (seed ^ C);
                for (Method m : helpers) {
                    clear(caches);
                    String s = call(m, n, key);
                    if (s == null) {
                        continue;
                    }
                    int sc = score(s);
                    if (sc > bestScore) {
                        bestScore = sc;
                        best = s;
                        bestSeed = seed;
                    }
                }
            }
            if (best == null) {
                continue;
            }
            decoded++;
            if (bestScore >= 3) {
                strong++;
                say("H\t" + f[0] + "\t" + n + "\t" + Long.toHexString(K) + "\t"
                        + Long.toHexString(C) + "\t" + Long.toHexString(bestSeed) + "\t"
                        + bestScore + "\t" + esc(best));
                perClass.merge(f[0], 1, Integer::sum);
            } else {
                say("W\t" + f[0] + "\t" + n + "\t" + bestScore + "\t" + esc(best));
            }
        }

        say("# rows=" + rows + " noClass=" + noClass + " noHelper=" + noHelper
                + " decoded=" + decoded + " strong=" + strong + " ownerLoads=" + ownerLoads
                + " ownerSeedUsed=" + ownerUsed + " classesWithStrong=" + perClass.size());
        say("# done");
        out.close();
    }

    private static List<Field> cachesOf(Class<?> c) {
        List<Field> cached = CACHE.get(c);
        if (cached != null) {
            return cached;
        }
        List<Field> out = new ArrayList<>();
        try {
            for (Field f : c.getDeclaredFields()) {
                if (f.getType() != String[].class || !Modifier.isStatic(f.getModifiers())) {
                    continue;
                }
                f.setAccessible(true);
                String[] arr = (String[]) f.get(null);
                if (arr == null) {
                    continue;
                }
                for (String s : arr) {
                    if (s == null) {
                        out.add(f);
                        break;
                    }
                }
            }
        } catch (Throwable t) {
            // no memo table
        }
        CACHE.put(c, out);
        return out;
    }

    private static void clear(List<Field> fields) {
        for (Field f : fields) {
            try {
                String[] arr = (String[]) f.get(null);
                if (arr != null) {
                    Arrays.fill(arr, null);
                }
            } catch (Throwable ignored) {
                // leave it
            }
        }
    }

    private static int score(String s) {
        if (!isText(s)) {
            return -1;
        }
        int sc = 0;
        if (s.indexOf(' ') >= 0) {
            sc += 3;
        }
        if (s.matches(".*[a-z]{3}.*")) {
            sc += 2;
        }
        if (s.matches(".*[A-Z]{3}.*")) {
            sc += 1;
        }
        if (s.length() > 6) {
            sc += 1;
        }
        return sc;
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
        if (s.length() < 2) {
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
        for (int i = 0; i < Math.min(s.length(), 220); i++) {
            char ch = s.charAt(i);
            if (ch == '\t' || ch == '\n' || ch == '\r') {
                b.append(' ');
            } else if (ch >= 0x20 && ch < 0x7F) {
                b.append(ch);
            } else {
                b.append(String.format("\\u%04x", (int) ch));
            }
        }
        return b.toString();
    }

    private static void say(String s) {
        if (out != null) {
            out.println(s);
            out.flush();
        }
    }

    private StrDump12() {
    }
}
