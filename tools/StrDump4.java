import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;

/**
 * v4: force Class.forName(name, true, knotLoader) for every marker class, then dump its static
 * string tables. Inside the live client the decode tables fill, so the plaintexts come out even
 * for classes the player never touched.
 */
public final class StrDump4 {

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
        String outPath = "live_force.tsv";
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
        ClassLoader loader = null;
        for (Class<?> c : inst.getAllLoadedClasses()) {
            if (c.getName().startsWith("org.rusherhack.") && c.getClassLoader() != null) {
                loader = c.getClassLoader();
                break;
            }
        }
        say("# loader=" + loader);
        if (list == null) {
            say("# no list=");
            out.close();
            return;
        }
        int ok = 0;
        int fail = 0;
        for (String line : Files.readAllLines(Paths.get(list), StandardCharsets.UTF_8)) {
            String n = line.trim();
            if (n.isEmpty() || n.startsWith("#")) {
                continue;
            }
            try {
                Class<?> c = Class.forName(n, true, loader);
                ok++;
                say("OK\t" + n);
                dumpClass(c);
            } catch (Throwable t) {
                fail++;
                String msg = t.getMessage();
                say("FAIL\t" + n + "\t" + t.getClass().getName()
                        + (msg == null ? "" : ": " + msg.replace('\t', ' ')));
            }
        }
        say("# classes ok=" + ok + " fail=" + fail);
        out.close();
    }

    private static void dumpClass(Class<?> c) {
        String name = c.getName();
        Field[] fs;
        try {
            fs = c.getDeclaredFields();
        } catch (Throwable t) {
            return;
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
                    for (int i = 0; i < Math.min(a.length, 5000); i++) {
                        if (a[i] != null) {
                            say("V\t" + name + "\t" + f.getName() + "\t" + i + "\t" + esc(a[i]));
                        }
                    }
                } else if (f.getType() == String.class) {
                    Object v = f.get(null);
                    if (v instanceof String) {
                        say("V\t" + name + "\t" + f.getName() + "\t-1\t" + esc((String) v));
                    }
                }
            } catch (Throwable t) {
                // unreadable field; skip
            }
        }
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

    private StrDump4() {
    }
}
