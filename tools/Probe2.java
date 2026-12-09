import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/** One class, one marker: what does its accessor actually do offline? */
public final class Probe2 {

    public static void main(String[] args) throws Exception {
        String jar = args[0];
        String cls = args[1];
        String marker = args[2];
        List<URL> urls = new ArrayList<>();
        urls.add(Paths.get(jar).toUri().toURL());
        for (int i = 3; i < args.length; i++) {
            urls.add(Paths.get(args[i]).toUri().toURL());
        }
        URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]),
                ClassLoader.getPlatformClassLoader());

        Class<?> c;
        try {
            c = Class.forName(cls, true, loader);
            System.out.println("LOAD OK " + cls);
        } catch (Throwable t) {
            System.out.println("LOAD FAIL " + t);
            return;
        }
        for (Field f : c.getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers()) && f.getType() == long.class) {
                try {
                    f.setAccessible(true);
                    System.out.println("seed " + f.getName() + " = " + f.getLong(null)
                            + " (0x" + Long.toHexString(f.getLong(null)) + ")");
                } catch (Throwable t) {
                    System.out.println("seed " + f.getName() + " unreadable: " + t.getClass().getSimpleName());
                }
            }
        }
        int n = 0;
        for (Method m : c.getDeclaredMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (!Modifier.isStatic(m.getModifiers()) || p.length != 1 || p[0] != String.class
                    || m.getReturnType() != String.class) {
                continue;
            }
            n++;
            m.setAccessible(true);
            try {
                Object r = m.invoke(null, marker);
                System.out.println("m" + n + " static? " + Modifier.isStatic(m.getModifiers())
                        + " -> " + repr((String) r));
            } catch (Throwable t) {
                Throwable root = t;
                while (root.getCause() != null) {
                    root = root.getCause();
                }
                System.out.println("m" + n + " THREW " + root.getClass().getSimpleName()
                        + ": " + root.getMessage());
            }
        }
        System.out.println("(String)String static methods: " + n);
    }

    private static String repr(String s) {
        if (s == null) {
            return "null";
        }
        StringBuilder b = new StringBuilder("\"" + s.length() + " chars: ");
        for (int i = 0; i < Math.min(s.length(), 60); i++) {
            char ch = s.charAt(i);
            b.append(ch >= 0x20 && ch < 0x7F ? ch : '.');
        }
        return b.append('"').toString();
    }

    private Probe2() {
    }
}
