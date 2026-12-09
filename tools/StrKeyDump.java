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
 * Decrypt ciphertexts inside the running client with the client's own (String, long) accessor.
 *
 *   mode=decrypt;rows=<tsv>;out=<tsv>
 * rows: distClass \t origClass \t marker \t keyHex \t escapedCipher
 */
public final class StrKeyDump {

    private static PrintWriter out;

    public static void agentmain(String args, Instrumentation inst) {
        try {
            run(args, inst);
        } catch (Throwable t) {
            say("FATAL " + t);
        }
    }

    private static void run(String args, Instrumentation inst) throws Exception {
        Map<String, String> kv = new HashMap<>();
        for (String part : (args == null ? "" : args).split(";")) {
            int eq = part.indexOf('=');
            if (eq > 0) {
                kv.put(part.substring(0, eq), part.substring(eq + 1));
            }
        }
        String rows = kv.get("rows");
        String outPath = kv.getOrDefault("out", "key_dump.tsv");
        out = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(outPath, true), StandardCharsets.UTF_8), true);
        say("# start " + new Date() + " rows=" + rows);

        Map<String, Class<?>> loaded = new HashMap<>();
        for (Class<?> c : inst.getAllLoadedClasses()) {
            if (c.getName().startsWith("org.rusherhack.")) {
                loaded.putIfAbsent(c.getName(), c);
            }
        }
        say("# loaded rusherhack classes=" + loaded.size());

        int rowsSeen = 0;
        int text = 0;
        for (String line : Files.readAllLines(Paths.get(rows), StandardCharsets.UTF_8)) {
            if (line.isEmpty() || line.startsWith("#") || line.startsWith("distClass")) {
                continue;
            }
            String[] f = line.split("\t", -1);
            if (f.length < 5) {
                continue;
            }
            rowsSeen++;
            Class<?> c = loaded.get(f[1]);
            if (c == null) {
                say(f[0] + "\t" + f[2] + "\tNoClass\t" + f[1]);
                continue;
            }
            long key;
            try {
                key = Long.parseUnsignedLong(f[3], 16);
            } catch (Throwable t) {
                continue;
            }
            String cipher = unesc(f[4]);
            String got = tryAccessors(c, cipher, key);
            if (got != null) {
                text++;
                say(f[0] + "\t" + f[2] + "\t" + esc(got));
            } else {
                say(f[0] + "\t" + f[2] + "\tno-result");
            }
        }
        say("# rows=" + rowsSeen + " text=" + text);
        out.close();
    }

    private static String tryAccessors(Class<?> c, String cipher, long key) {
        for (Method m : c.getDeclaredMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (!Modifier.isStatic(m.getModifiers()) || m.getReturnType() != String.class) {
                continue;
            }
            if (!(p.length == 2 && p[0] == String.class && p[1] == long.class)) {
                continue;
            }
            try {
                m.setAccessible(true);
                Object r = m.invoke(null, cipher, key);
                if (r instanceof String s && isText(s)) {
                    return s;
                }
            } catch (Throwable t) {
                // try the next accessor
            }
        }
        return null;
    }

    private static boolean isText(String s) {
        if (s.isEmpty() || s.length() > 400) {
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

    private static String unesc(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '\\' && i + 5 < s.length() + 0 && s.charAt(i + 1) == 'u') {
                try {
                    b.append((char) Integer.parseInt(s.substring(i + 2, i + 6), 16));
                    i += 5;
                    continue;
                } catch (Throwable ignored) {
                    // fall through
                }
            }
            b.append(ch);
        }
        return b.toString();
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

    private StrKeyDump() {
    }
}
