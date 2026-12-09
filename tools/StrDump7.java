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
 * v7: exact-key live pass.  key = K ^ (seed ^ C), with C from the static scan (ZkmCSites) and the
 * seed read from the live class, so the licence-gated classes decrypt correctly this time.
 *
 *   mode=exact;list=<class\tn\tK\tC\tseedOwner\tseedName\tid>;out=<tsv>
 */
public final class StrDump7 {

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
        String outPath = "live_exact.tsv";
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

        int rows = 0;
        int noClass = 0;
        int noHelper = 0;
        int noSeed = 0;
        int hits = 0;
        int readable = 0;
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
                try {
                    Class<?> owner = loaded.get(f[4].replace('/', '.'));
                    Class<?> target = owner == null ? c : owner;
                    Field sf = target.getDeclaredField(f[5]);
                    sf.setAccessible(true);
                    if (sf.getType() == long.class) {
                        seeds.add(sf.getLong(null));
                    }
                } catch (Throwable t) {
                    // fall through to the whole-class scan
                }
            }
            if (seeds.isEmpty()) {
                try {
                    for (Field fl : c.getDeclaredFields()) {
                        if (Modifier.isStatic(fl.getModifiers()) && fl.getType() == long.class) {
                            fl.setAccessible(true);
                            seeds.add(fl.getLong(null));
                        }
                    }
                } catch (Throwable t) {
                    // keep whatever we have
                }
            }
            if (seeds.isEmpty()) {
                noSeed++;
                continue;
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

            for (long seed : seeds) {
                long key = K ^ (seed ^ C);
                for (Method m : helpers) {
                    String s = call(m, n, key);
                    if (s == null) {
                        continue;
                    }
                    boolean text = isText(s);
                    if (text) {
                        readable++;
                    }
                    say((text ? "H\t" : "N\t") + f[0] + "\t" + n + "\t" + Long.toHexString(K)
                            + "\t" + Long.toHexString(C) + "\t" + Long.toHexString(seed)
                            + "\t" + esc(s));
                    if (text) {
                        hits++;
                        perClass.merge(f[0], 1, Integer::sum);
                    }
                    break;
                }
            }
        }

        say("# rows=" + rows + " noClass=" + noClass + " noHelper=" + noHelper
                + " noSeed=" + noSeed + " hits=" + hits + " readable=" + readable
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
        for (int i = 0; i < Math.min(s.length(), 200); i++) {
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

    private StrDump7() {
    }
}
