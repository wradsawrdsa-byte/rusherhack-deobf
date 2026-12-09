import java.lang.reflect.*;
import java.net.*;
import java.nio.file.*;
public class Scratch {
  public static void main(String[] a) throws Exception {
    URL[] urls = new URL[]{ Paths.get(a[0]).toUri().toURL() };
    URLClassLoader l = new URLClassLoader(urls, ClassLoader.getPlatformClassLoader());
    Class<?> c = Class.forName(a[1], true, l);
    for (Field f : c.getDeclaredFields()) {
      if (f.getType() != long.class || !Modifier.isStatic(f.getModifiers())) continue;
      f.setAccessible(true);
      System.out.println("seed field " + f.getName() + " = " + f.getLong(null));
    }
    for (Method m : c.getDeclaredMethods()) {
      if (!Modifier.isStatic(m.getModifiers())) continue;
      Class<?>[] p = m.getParameterTypes();
      if (p.length == 2 && p[0] == long.class && p[1] == long.class)
        System.out.println("resolver " + m.getName() + " -> " + m.getReturnType().getSimpleName());
    }
  }
}
