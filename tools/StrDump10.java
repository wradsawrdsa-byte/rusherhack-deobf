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
import java.util.Date;
import java.util.List;

/**
 * v10: does ANY loaded accessor turn a marker into real text?
 *
 * For a sample of markers, every static (String)String method of every loaded rusherhack class is
 * tried, and only answers that look like genuine UI text are logged -- words with a space, an
 * ALL_CAPS token, or a translation key. Symbol soup is discarded silently.
 *
 *   mode=probe;list=<markers.txt>;out=<tsv>
 */
public final class StrDump10 {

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
        String outPath = "live_marker_probe.tsv";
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
        List<String> markers = new ArrayList<>();
        for (String line : Files.readAllLines(Paths.get(list), StandardCharsets.UTF_8)) {
            String s = line.trim();
            if (!s.isEmpty() && !s.startsWith("#")) {
                markers.add(s);
            }
        }

        List<Method> methods = new ArrayList<>();
        for (Class<?> c : inst.getAllLoadedClasses()) {
            if (!c.getName().startsWith("org.rusherhack.")) {
                continue;
            }
            try {
                for (Method m : c.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (Modifier.isStatic(m.getModifiers()) && p.length == 1 && p[0] == String.class
                            && m.getReturnType() == String.class) {
                        m.setAccessible(true);
                        methods.add(m);
                    }
                }
            } catch (Throwable t) {
                // skip class
            }
        }
        say("# markers=" + markers.size() + " candidateMethods=" + methods.size());

        int readable = 0;
        int distinct = 0;
        for (String marker : markers) {
            int mine = 0;
            for (Method m : methods) {
                String s = call(m, marker);
                if (s == null || !looksReal(s)) {
                    continue;
                }
                say("R\t" + marker + "\t" + m.getDeclaringClass().getName() + "." + m.getName()
                        + "\t" + esc(s));
                mine++;
                readable++;
                if (mine >= 3) {
                    break;
                }
            }
            if (mine > 0) {
                distinct++;
            }
        }
        say("# readable=" + readable + " markersWithAnswer=" + distinct + "/" + markers.size());
        say("# done");
        out.close();
    }

    private static String call(Method m, String marker) {
        try {
            Object r = m.invoke(null, marker);
            return (r instanceof String) ? (String) r : null;
        } catch (Throwable t) {
            return null;
        }
    }

    /** Words with a space, an ALL_CAPS token, or a translation key -- not symbol soup. */
    private static boolean looksReal(String s) {
        if (s.length() < 3 || s.length() > 240) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < 0x20 || ch > 0x7E) {
                return false;
            }
        }
        int letters = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetter(s.charAt(i))) {
                letters++;
            }
        }
        if (letters < s.length() * 0.5) {
            return false;
        }
        return s.matches(".*[A-Za-z]{2,} [A-Za-z0-9'(),.:;%\\-]+.*")
                || s.matches("[A-Z][A-Z0-9_]{2,}")
                || s.matches("[a-z][a-z0-9_.]{3,}");
    }

    private static String esc(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < Math.min(s.length(), 160); i++) {
            char ch = s.charAt(i);
            b.append(ch >= 0x20 && ch < 0x7F ? ch : '.');
        }
        return b.toString();
    }

    private static void say(String s) {
        if (out != null) {
            out.println(s);
            out.flush();
        }
    }

    private StrDump10() {
    }
}
