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
import java.util.List;

/**
 * Attach-time probe: call a class's own ZKM (int,long)String decryptor INSIDE the running game.
 *
 * Offline the same call returns ciphertext because the class never fills its decode tables
 * outside Minecraft. Inside the live client the state is complete, so the plaintext comes out.
 *
 * Rows file: <binary class>\t<n>\t<K>\t<C>   (n, K, C from the site and its method prologue)
 * Log format: class \t n \t K \t C \t keyKind \t plaintext
 */
public final class StrAgent {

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
        String rows = null;
        String mode = "probe";
        String outPath = "live_strdump.tsv";
        for (String part : (args == null ? "" : args).split(";")) {
            if (part.startsWith("rows=")) {
                rows = part.substring(5);
            } else if (part.startsWith("out=")) {
                outPath = part.substring(4);
            } else if (part.startsWith("mode=")) {
                mode = part.substring(5);
            }
        }
        if (mode.equals("scan")) {
            scan();
            out.close();
            return;
        }
        if (mode.equals("dump")) {
            dump();
            out.close();
            return;
        }
        out = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(outPath, true), StandardCharsets.UTF_8), true);
        say("# start " + new Date() + " pid=" + ProcessHandle.current().pid());
        if (rows == null) {
            say("# no rows=");
            out.close();
            return;
        }
        List<String> lines = Files.readAllLines(Paths.get(rows), StandardCharsets.UTF_8);
        for (String line : lines) {
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] f = line.split("\t");
            if (f.length < 4) {
                continue;
            }
            Class<?> c = find(f[0]);
            if (c == null) {
                say(f[0] + "\t" + f[1] + "\t" + f[2] + "\t" + f[3] + "\tNotLoaded\t");
                continue;
            }
            String n = f[1];
            String k = f[2];
            String cc = f[3];
            String res = probe(c, Integer.decode(n), Long.decode(k), Long.decode(cc));
            say(f[0] + "\t" + n + "\t" + k + "\t" + cc + "\t" + res);
        }
        say("# done");
        out.close();
    }

    private static void scan() {
        int all = 0;
        int rh = 0;
        int withHelper = 0;
        for (Class<?> c : inst.getAllLoadedClasses()) {
            all++;
            String name = c.getName();
            if (!name.startsWith("org.rusherhack.")) {
                continue;
            }
            rh++;
            String helper = null;
            try {
                for (Method m : c.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (Modifier.isStatic(m.getModifiers()) && p.length == 2 && p[0] == int.class
                            && p[1] == long.class && m.getReturnType() == String.class) {
                        helper = m.getName();
                        break;
                    }
                }
            } catch (Throwable t) {
                continue;
            }
            if (helper != null) {
                withHelper++;
                say("RH\t" + name + "\t" + helper);
            }
        }
        say("# loaded=" + all + " rusherhack=" + rh + " withHelper=" + withHelper);
    }

    private static void dump() {
        int classes = 0;
        int values = 0;
        for (Class<?> c : inst.getAllLoadedClasses()) {
            String name = c.getName();
            if (!name.startsWith("org.rusherhack.")) {
                continue;
            }
            classes++;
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
                        int lim = Math.min(a.length, 4000);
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
        say("# dumped classes=" + classes + " values=" + values);
    }

    private static Class<?> find(String name) {
        for (Class<?> c : inst.getAllLoadedClasses()) {
            if (c.getName().equals(name)) {
                return c;
            }
        }
        return null;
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
            long[][] kinds = {
                    {seed ^ K ^ C, 1}, {seed ^ K, 2}, {seed ^ C, 3}, {K ^ C, 4}, {seed, 5},
            };
            for (long[] kind : kinds) {
                for (Method m : c.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (!Modifier.isStatic(m.getModifiers()) || p.length != 2
                            || p[0] != int.class || p[1] != long.class
                            || m.getReturnType() != String.class) {
                        continue;
                    }
                    try {
                        m.setAccessible(true);
                        Object r = m.invoke(null, n, kind[0]);
                        if (!(r instanceof String)) {
                            continue;
                        }
                        String s = (String) r;
                        if (isText(s)) {
                            return "kind" + (int) kind[1] + "\t" + esc(s);
                        }
                        if (raw.length() < 120) {
                            raw.append("kind").append((int) kind[1]).append('=').append(esc(s)).append(' ');
                        }
                    } catch (Throwable t) {
                        // helper not usable for this key; keep trying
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
        for (int i = 0; i < Math.min(s.length(), 100); i++) {
            char ch = s.charAt(i);
            if (ch >= 0x20 && ch < 0x7F) {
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

    private StrAgent() {
    }
}
