import java.net.*;
import java.nio.file.*;
import java.util.*;
public class Why2 {
  public static void main(String[] a) throws Exception {
    List<URL> urls = new ArrayList<>();
    urls.add(Paths.get(a[0]).toUri().toURL());
    for (String lib : System.getProperty("libs", "").split(java.io.File.pathSeparator))
      if (!lib.isBlank()) urls.add(Paths.get(lib).toUri().toURL());
    URLClassLoader l = new URLClassLoader(urls.toArray(new URL[0]), ClassLoader.getPlatformClassLoader());
    Class<?> c;
    try { c = Class.forName(a[1], true, l); System.out.println("loaded ok"); }
    catch (Throwable t) { System.out.println("init failed: " + t); t.printStackTrace(); return; }
    try {
      int n = 0;
      for (java.lang.reflect.Method m : c.getDeclaredMethods()) {
        try {
          Class<?>[] p = m.getParameterTypes();
          if (p.length == 2 && p[0] == long.class && p[1] == long.class) {
            System.out.println("  helper " + m.getName() + " -> " + m.getReturnType().getSimpleName());
            n++;
          }
        } catch (Throwable t) { System.out.println("  bad method " + m.getName() + ": " + t); }
      }
      System.out.println("helpers=" + n);
    } catch (Throwable t) { System.out.println("getDeclaredMethods failed: " + t); }
  }
}
