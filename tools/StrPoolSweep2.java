import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Decrypt each loaded class's own encrypted constants with that class's own accessor.
 *
 * Accessors come in both shapes here -- (String)String for the cipher proper, (String,long)String
 * where a key constant is passed -- so both are tried, the plain (String) form first.
 *
 *   mode=pool;jar=<clientJar>;out=<tsv>
 */
public final class StrPoolSweep2 {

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
        String jarPath = kv.get("jar");
        String outPath = kv.getOrDefault("out", "pool.tsv");
        out = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(outPath, true), StandardCharsets.UTF_8), true);
        say("# start " + new Date() + " jar=" + jarPath);

        Map<String, Class<?>> loaded = new HashMap<>();
        for (Class<?> c : inst.getAllLoadedClasses()) {
            loaded.putIfAbsent(c.getName(), c);
        }
        say("# loaded classes=" + loaded.size());

        int classes = 0;
        int ciphertexts = 0;
        int results = 0;
        try (ZipFile zip = new ZipFile(Paths.get(jarPath).toFile())) {
            var en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                String ename = e.getName();
                if (!ename.endsWith(".class") || !ename.startsWith("org/rusherhack/")) {
                    continue;
                }
                String cls = ename.substring(0, ename.length() - 6).replace('/', '.');
                Class<?> c = loaded.get(cls);
                if (c == null) {
                    continue;
                }
                List<Method> plain = new ArrayList<>();
                List<Method> keyed = new ArrayList<>();
                for (Method m : c.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (!Modifier.isStatic(m.getModifiers()) || m.getReturnType() != String.class) {
                        continue;
                    }
                    if (p.length == 1 && p[0] == String.class) {
                        m.setAccessible(true);
                        plain.add(m);
                    } else if (p.length == 2 && p[0] == String.class && p[1] == long.class) {
                        m.setAccessible(true);
                        keyed.add(m);
                    }
                }
                if (plain.isEmpty() && keyed.isEmpty()) {
                    continue;
                }
                classes++;
                Pool pool;
                try (var in = new BufferedInputStream(zip.getInputStream(e))) {
                    pool = parse(in.readAllBytes());
                } catch (Throwable t) {
                    continue;
                }
                Set<String> seen = new LinkedHashSet<>();
                for (String cipher : pool.strings) {
                    ciphertexts++;
                    for (Method m : plain) {
                        String text = call1(m, cipher);
                        if (text != null && seen.add(text)) {
                            results++;
                            say(cls + "\t" + text.length() + "\t" + esc(text));
                        }
                    }
                    if (plain.isEmpty()) {
                        for (long key : pool.longs) {
                            for (Method m : keyed) {
                                String text = call2(m, cipher, key);
                                if (text != null && seen.add(text)) {
                                    results++;
                                    say(cls + "\t" + text.length() + "\t" + esc(text));
                                }
                            }
                        }
                    }
                }
            }
        }
        say("# classes=" + classes + " ciphertexts=" + ciphertexts + " plaintexts=" + results);
        out.close();
    }

    private static final class Pool {
        final List<String> strings = new ArrayList<>();
        final List<Long> longs = new ArrayList<>();
    }

    private static Pool parse(byte[] b) {
        Pool p = new Pool();
        int pos = 8;
        int count = u2(b, pos);
        pos += 2;
        for (int i = 1; i < count; i++) {
            int tag = b[pos++] & 0xFF;
            switch (tag) {
                case 1: {
                    int len = u2(b, pos);
                    pos += 2;
                    String s = new String(b, pos, len, StandardCharsets.UTF_8);
                    pos += len;
                    if (!s.isEmpty() && looksEncrypted(s)) {
                        p.strings.add(s);
                    }
                    break;
                }
                case 5: {
                    long v = 0L;
                    for (int k = 0; k < 8; k++) {
                        v = (v << 8) | (b[pos + k] & 0xFFL);
                    }
                    p.longs.add(v);
                    pos += 8;
                    i++;
                    break;
                }
                case 6:
                    pos += 8;
                    i++;
                    break;
                case 7:
                case 8:
                case 16:
                case 19:
                case 20:
                    pos += 2;
                    break;
                case 15:
                    pos += 3;
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 11:
                case 12:
                case 17:
                case 18:
                    pos += 4;
                    break;
                default:
                    return p;
            }
        }
        return p;
    }

    private static boolean looksEncrypted(String s) {
        if (s.length() < 6) {
            return false;
        }
        int odd = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < 0x20 || ch > 0x7E) {
                odd++;
            }
        }
        return odd >= s.length() * 0.2;
    }

    private static int u2(byte[] b, int pos) {
        return ((b[pos] & 0xFF) << 8) | (b[pos + 1] & 0xFF);
    }

    private static String call1(Method m, String cipher) {
        try {
            Object r = m.invoke(null, cipher);
            if (r instanceof String s && isText(s)) {
                return s;
            }
        } catch (Throwable t) {
            // not this accessor
        }
        return null;
    }

    private static String call2(Method m, String cipher, long key) {
        try {
            Object r = m.invoke(null, cipher, key);
            if (r instanceof String s && isText(s)) {
                return s;
            }
        } catch (Throwable t) {
            // wrong key
        }
        return null;
    }

    private static boolean isText(String s) {
        if (s.length() < 2 || s.length() > 400) {
            return false;
        }
        int good = 0;
        int letters = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if ((ch >= 0x20 && ch < 0x7F) || ch == '\n' || ch == '\t') {
                good++;
            }
            if (Character.isLetter(ch)) {
                letters++;
            }
        }
        return good >= s.length() * 0.95 && letters >= s.length() * 0.5;
    }

    private static String esc(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < Math.min(s.length(), 300); i++) {
            char ch = s.charAt(i);
            b.append(ch == '\t' || ch == '\n' || ch == '\r' ? ' ' : ch);
        }
        return b.toString();
    }

    private static void say(String s) {
        if (out != null) {
            out.println(s);
            out.flush();
        }
    }

    private StrPoolSweep2() {
    }
}
