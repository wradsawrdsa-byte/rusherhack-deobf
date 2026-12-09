import java.lang.reflect.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;

/**
 * Replays the seed expression at the top of a class's `<clinit>` without initialising the class.
 *
 * The prologue is always
 *
 *     ldc2_w k1; ldc2_w k2; MethodHandles.lookup().lookupClass(); yd.a(JJObject)u;
 *     ldc2_w k3; u.a(J)J; putstatic seed:J
 *
 * so the seed is `yd.a(k1, k2, <class>).a(k3)`. Running only that gives the seed for classes whose
 * `<clinit>` dies later on Minecraft registry bootstrap.
 *
 * Args: jar  class  seedField  k1  k2  k3
 */
public final class SeedProbe {
    public static void main(String[] a) throws Exception {
        List<URL> urls = new ArrayList<>();
        urls.add(Paths.get(a[0]).toUri().toURL());
        for (String lib : System.getProperty("libs", "").split(java.io.File.pathSeparator))
            if (!lib.isBlank()) urls.add(Paths.get(lib).toUri().toURL());
        URLClassLoader l = new URLClassLoader(urls.toArray(new URL[0]), ClassLoader.getPlatformClassLoader());

        Class<?> target = Class.forName(a[1], false, l);
        long k1 = Long.parseLong(a[2]);
        long k2 = Long.parseLong(a[3]);
        long k3 = Long.parseLong(a[4]);

        Class<?> yd = Class.forName("org.rusherhack.client.impl.yd", true, l);
        Method factory = null;
        for (Method m : yd.getDeclaredMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (Modifier.isStatic(m.getModifiers()) && p.length == 3
                    && p[0] == long.class && p[1] == long.class && m.getReturnType() != void.class) {
                factory = m;
                break;
            }
        }
        if (factory == null) {
            System.out.println("no (JJClass) factory in yd");
            return;
        }
        factory.setAccessible(true);
        Object wrapper = factory.invoke(null, k1, k2, target);
        System.out.println("factory -> " + (wrapper == null ? "null" : wrapper.getClass().getName()));

        Method call = null;
        for (Method m : wrapper.getClass().getMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (p.length == 1 && p[0] == long.class && m.getReturnType() == long.class) {
                call = m;
                break;
            }
        }
        if (call == null) {
            System.out.println("no (J)J on the wrapper");
            return;
        }
        call.setAccessible(true);
        System.out.println("seed = " + call.invoke(wrapper, k3));

        // cross-check against reflection when the class does initialise
        try {
            Class<?> init = Class.forName(a[1], true, l);
            Field f = init.getDeclaredField(a.length > 5 ? a[5] : "a");
            f.setAccessible(true);
            System.out.println("reflected = " + f.getLong(null));
        } catch (Throwable t) {
            System.out.println("reflected = <class cannot initialise: " + t.getClass().getSimpleName() + ">");
        }
    }
}
