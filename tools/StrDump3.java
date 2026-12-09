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
import java.util.Date;

/**
 * Live JVM probe, v3. Distinct class name because the system class loader caches the first
 * agent class it defines, so a rebuilt agent under the same name is silently ignored.
 *
 *   mode=dump            -> every static String / String[] value of every loaded rusherhack class
 *   mode=probe;rows=...  -> call each class's own (int,long)String decryptor for the given sites
 */
public final class StrDump3 {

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
        String mode = "dump";
        String rows = null;
        String outPath = "live_dump.tsv";
        for (String part : (args == null ? "" : args).split(";")) {
            if (part.startsWith("mode=")) {
                mode = part.substring(5);
            } else if (part.startsWith("rows=")) {
                rows = part.substring(5);
            } else if (part.startsWith("out=")) {
                outPath = part.substring(4);
            }
        }
        out = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(outPath, true), StandardCharsets.UTF_8), true);
        say("# start " + new Date() + " pid=" + ProcessHandle.current().pid() + " mode=" + mode);
        if (mode.equals("dump")) {
            dump();
        } else {
            probeAll(rows);
        }
        say("# done");
        out.close();
    }

    private static void dump() {
        int classes = 0;
        int rh = 0;
        int values = 0;
        for (Class<?> c : inst.getAllLoadedClasses()) {
            classes++;
            String name = c.getName();
            if (!name.startsWith("org.rusherhack.")) {
                continue;
            }
            rh++;
            Field[] fs;
            try {
                fs = c.getDeclaredFields();
            } catch (Throwable t) {
                continue;
            }
            for (Field f : fs) {
                if (!Modifier.isStatic(f.getModifiers())) {
                    continue;
                }
                try {
                    f.setAccessible(true);
                    if (f.getType() == String[].class) {
                        String[] a = (String[]) f.get(null);
                        if (a == null) {
                            continue;
                        }
                        int lim = Math.min(a.length, 5000);
                        for (int i = 0; i < lim; i++) {
                            if (a[i] == null) {
                                continue;
                            }
                            say(name + "\t" + f.getName() + "\t" + i + "\t" + esc(a[i]));
                            values++;
                        }
                    } else if (f.getType() == String.class) {
                        Object v = f.get(null);
                        if (v instanceof String) {
                            say(name + "\t" + f.getName() + "\t-1\t" + esc((String) v));
                            values++;
                        }
                    }
                } catch (Throwable t) {
                    // unreadable field; skip
                }
            }
        }
        say("# dumped loaded=" + classes + " rusherhack=" + rh + " values=" + values);
    }

    private static void probeAll(String rows) throws Exception {
        if (rows == null) {
            say("# mode=probe without rows=");
            return;
        }
        for (String line : Files.readAllLines(Paths.get(rows), StandardCharsets.UTF_8)) {
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] f = line.split("\t");
            if (f.length < 4) {
                continue;
            }
            Class<?> c = null;
            for (Class<?> cand : inst.getAllLoadedClasses()) {
                if (cand.getName().equals(f[0])) {
                    c = cand;
                    break;
                }
            }
            if (c == null) {
                say(f[0] + "\t" + f[1] + "\tNotLoaded");
                continue;
            }
            say(f[0] + "\t" + f[1] + "\t" + probe(c, Integer.decode(f[1]),
                    Long.decode(f[2]), Long.decode(f[3])));
        }
    }

    private static String probe(Class<?> c, int n, long K, long C) {
        StringBuilder raw = new StringBuilder();
        for (Field fld : c.getDeclaredFields()) {
            if (!Modifier.isStatic(fld.getModifiers()) || fld.getType() != long.class) {
                continue;
            }
            long seed;
            try {
                fld.setAccessible(true);
                seed = fld.getLong(null);
            } catch (Throwable t) {
                continue;
            }
            long[][] kinds = {{seed ^ K ^ C, 1}, {seed ^ K, 2}, {seed ^ C, 3}, {K ^ C, 4}};
            for (long[] kind : kinds) {
                for (Method m : c.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (!Modifier.isStatic(m.getModifiers()) || p.length != 2 || p[0] != int.class
                            || p[1] != long.class || m.getReturnType() != String.class) {
                        continue;
                    }
                    try {
                        m.setAccessible(true);
                        Object r = m.invoke(null, n, kind[0]);
                        if (r instanceof String) {
                            String s = (String) r;
                            if (isText(s)) {
                                return "kind" + (int) kind[1] + "\t" + esc(s);
                            }
                            if (raw.length() < 100) {
                                raw.append('k').append((int) kind[1]).append('=').append(esc(s)).append(' ');
                            }
                        }
                    } catch (Throwable t) {
                        // keep trying
                    }
                }
            }
        }
        return "no-text\t" + raw;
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

    private StrDump3() {
    }
}
