import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Date;

/**
 * v5: resolve <enc:HEX> pool ids by asking the live client's own lookup methods.
 *
 * The client ships calls like RenderImpl3.field201("<enc:5091456c>") where field201 is a
 * static (String)String pool accessor. Every static single-String-returning method of every
 * loaded rusherhack class is tried against every id; results are logged per method so the
 * winning accessor can be picked by coverage afterwards.
 *
 *   mode=pool;list=<markers.txt>;out=<tsv>
 */
public final class StrDump5 {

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
        String outPath = "live_pool.tsv";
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
        Set<String> ids = new LinkedHashSet<>();
        for (String line : Files.readAllLines(Paths.get(list), StandardCharsets.UTF_8)) {
            String s = line.trim();
            if (!s.isEmpty() && !s.startsWith("#")) {
                ids.add(s);
            }
        }
        say("# ids=" + ids.size());

        List<Method> methods = new ArrayList<>();
        for (Class<?> c : inst.getAllLoadedClasses()) {
            if (!c.getName().startsWith("org.rusherhack.")) {
                continue;
            }
            Method[] ms;
            try {
                ms = c.getDeclaredMethods();
            } catch (Throwable t) {
                continue;
            }
            for (Method m : ms) {
                Class<?>[] p = m.getParameterTypes();
                if (!Modifier.isStatic(m.getModifiers()) || p.length != 1 || p[0] != String.class
                        || m.getReturnType() != String.class) {
                    continue;
                }
                try {
                    m.setAccessible(true);
                } catch (Throwable t) {
                    continue;
                }
                methods.add(m);
            }
        }
        say("# candidate accessors=" + methods.size());

        Map<String, Integer> coverage = new LinkedHashMap<>();
        for (Method m : methods) {
            int good = 0;
            for (String id : ids) {
                String r = call(m, id);
                if (r != null && isText(r) && !r.equals(id)) {
                    good++;
                }
            }
            if (good > 0) {
                coverage.put(m.getDeclaringClass().getName() + "." + m.getName(), good);
            }
        }
        for (Map.Entry<String, Integer> e : coverage.entrySet()) {
            say("# cover " + e.getValue() + "\t" + e.getKey());
        }
        say("# accessors with hits=" + coverage.size());

        for (Method m : methods) {
            String key = m.getDeclaringClass().getName() + "." + m.getName();
            if (!coverage.containsKey(key)) {
                continue;
            }
            for (String id : ids) {
                String r = call(m, id);
                if (r == null || !isText(r) || r.equals(id)) {
                    continue;
                }
                String plain = unwrap(r);
                if (plain.isEmpty()) {
                    continue;
                }
                say("R\t" + id + "\t" + key + "\t" + esc(plain));
            }
        }
        say("# done");
        out.close();
    }

    private static String call(Method m, String id) {
        try {
            Object r = m.invoke(null, id);
            return (r instanceof String) ? (String) r : null;
        } catch (Throwable t) {
            return null;
        }
    }

    /** Live pool values look like token \u0008 plaintext \u0008 token. */
    private static String unwrap(String s) {
        if (s.indexOf('\u0008') < 0) {
            return s;
        }
        String best = "";
        for (String seg : s.split("\u0008")) {
            if (seg.length() > best.length() && !seg.matches("[a-z0-9]{8,14}")) {
                best = seg;
            }
        }
        return best;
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
        for (int i = 0; i < s.length(); i++) {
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

    private StrDump5() {
    }
}
