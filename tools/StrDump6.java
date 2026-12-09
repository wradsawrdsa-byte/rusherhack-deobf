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
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * v6: replay the known decryptor sites against the LIVE class.
 *
 * Offline the same call fails because a class never fills its pool outside the game, and because
 * the per-method XOR constant cannot always be recovered statically. Inside the running client the
 * pool is populated, so try the site's (n, K) with the class's real seed field and a few key
 * shapes; the pool is indexed by n, so the correct answer usually shows up regardless of key.
 *
 *   mode=rows;list=<class\tn\tK>;out=<tsv>
 */
public final class StrDump6 {

    private static PrintWriter out;
    private static Instrumentation inst;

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
        String outPath = "live_sweep.tsv";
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
        }
        say("# loaded=" + loaded.size());

        int rows = 0;
        int noClass = 0;
        int noHelper = 0;
        int hits = 0;
        int helperClasses = 0;
        Map<String, Integer> perClass = new HashMap<>();

        for (String line : Files.readAllLines(Paths.get(list), StandardCharsets.UTF_8)) {
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] f = line.split("\t");
            if (f.length < 3) {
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
            try {
                n = Integer.decode(f[1]);
                K = Long.decode(f[2]);
            } catch (NumberFormatException e) {
                continue;
            }
            List<Method> helpers = new ArrayList<>();
            List<Long> seeds = new ArrayList<>();
            try {
                for (Method m : c.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (Modifier.isStatic(m.getModifiers()) && p.length == 2 && p[0] == int.class
                            && p[1] == long.class && m.getReturnType() == String.class) {
                        m.setAccessible(true);
                        helpers.add(m);
                    }
                }
                for (Field fl : c.getDeclaredFields()) {
                    if (Modifier.isStatic(fl.getModifiers()) && fl.getType() == long.class) {
                        fl.setAccessible(true);
                        seeds.add(fl.getLong(null));
                    }
                }
            } catch (Throwable t) {
                continue;
            }
            if (helpers.isEmpty()) {
                noHelper++;
                continue;
            }
            helperClasses++;

            List<long[]> keys = new ArrayList<>();
            keys.add(new long[]{0L, 0});
            keys.add(new long[]{K, 1});
            for (long seed : seeds) {
                keys.add(new long[]{seed ^ K, 2});
                keys.add(new long[]{K ^ seed, 3});
            }
            boolean found = false;
            for (Method m : helpers) {
                for (long[] kk : keys) {
                    String s = call(m, n, kk[0]);
                    if (s != null && isText(s) && !looksLikeMarker(s)) {
                        say("H\t" + f[0] + "\t" + n + "\t" + Long.toHexString(K) + "\tkey"
                                + (int) kk[1] + "\t" + esc(s));
                        hits++;
                        perClass.merge(f[0], 1, Integer::sum);
                        found = true;
                        break;
                    }
                }
                if (found) {
                    break;
                }
            }
        }

        say("# rows=" + rows + " noClass=" + noClass + " noHelper=" + noHelper
                + " helperClasses=" + helperClasses + " hits=" + hits
                + " classesWithHits=" + perClass.size());
        say("# done");
        out.close();
    }

    private static String call(Method m, int n, long key) {
        try {
            Object r = m.invoke(null, n, key);
            return (r instanceof String) ? (String) r : null;
        } catch (Throwable t) {
            return null;
        }
    }

    private static boolean looksLikeMarker(String s) {
        return s.startsWith("<enc:") || s.matches("[a-z0-9]{8,14}");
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
        for (int i = 0; i < Math.min(s.length(), 160); i++) {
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

    private StrDump6() {
    }
}
