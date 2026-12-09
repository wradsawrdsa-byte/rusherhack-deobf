import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * v9: resolve each marker through the exact accessor the Vineflower tree names.
 *
 *   class \t method \t marker \t file
 *
 * The call is C_XXXX.method("<enc:HEX>") in VF, so both the receiver and the method are known --
 * no sweeping needed. Static methods are called directly; an instance method is retried through a
 * static INSTANCE field when the class has one.
 */
public final class StrDump9 {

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
        String outPath = "live_markers.tsv";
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
        int noMethod = 0;
        int decoded = 0;
        int text = 0;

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
                say("NC\t" + f[0] + "\t" + f[2]);
                continue;
            }
            String method = f[1];
            String marker = f[2];
            Method target = null;
            boolean isStatic = false;
            for (Method m : c.getDeclaredMethods()) {
                if (!m.getName().equals(method)) {
                    continue;
                }
                Class<?>[] p = m.getParameterTypes();
                if (p.length != 1 || p[0] != String.class || m.getReturnType() != String.class) {
                    continue;
                }
                target = m;
                isStatic = Modifier.isStatic(m.getModifiers());
                break;
            }
            if (target == null) {
                noMethod++;
                say("NM\t" + f[0] + "\t" + method + "\t" + marker);
                continue;
            }
            Object receiver = null;
            if (!isStatic) {
                receiver = instanceOf(c);
                if (receiver == null) {
                    noMethod++;
                    say("NI\t" + f[0] + "\t" + method + "\t" + marker);
                    continue;
                }
            }
            try {
                target.setAccessible(true);
                Object r = target.invoke(receiver, marker);
                if (r instanceof String s) {
                    decoded++;
                    boolean ok = isText(s);
                    if (ok) {
                        text++;
                    }
                    say((ok ? "R\t" : "Q\t") + f[0] + "\t" + method + "\t" + marker
                            + "\t" + esc(s));
                }
            } catch (Throwable t) {
                say("E\t" + f[0] + "\t" + method + "\t" + marker + "\t" + t.getClass().getSimpleName());
            }
        }

        say("# rows=" + rows + " noClass=" + noClass + " noMethod=" + noMethod
                + " decoded=" + decoded + " text=" + text);
        say("# done");
        out.close();
    }

    private static Object instanceOf(Class<?> c) {
        for (String fname : new String[]{"INSTANCE", "instance", "I", "a"}) {
            try {
                var f = c.getDeclaredField(fname);
                if (!Modifier.isStatic(f.getModifiers())) {
                    continue;
                }
                f.setAccessible(true);
                Object v = f.get(null);
                if (c.isInstance(v)) {
                    return v;
                }
            } catch (Throwable ignored) {
                // next candidate
            }
        }
        try {
            var ctor = c.getDeclaredConstructor();
            ctor.setAccessible(true);
            return ctor.newInstance();
        } catch (Throwable ignored) {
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

    private StrDump9() {
    }
}
