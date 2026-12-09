import java.net.*;
import java.nio.file.*;
public class Why {
  public static void main(String[] a) throws Exception {
    URL[] u = new URL[]{Paths.get(a[0]).toUri().toURL()};
    URLClassLoader l = new URLClassLoader(u, ClassLoader.getPlatformClassLoader());
    try { Class.forName(a[1], true, l); System.out.println("loaded ok"); }
    catch (Throwable t) { t.printStackTrace(); }
  }
}
