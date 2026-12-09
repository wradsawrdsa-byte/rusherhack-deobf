package org.rusherhack.launcher;

import java.util.HashMap;

public final class Bootstrap {
   private Bootstrap() {
   }

   public static void execMain(Runnable var0) {
      Thread var1 = Thread.currentThread();
      ClassLoader var2 = var1.getContextClassLoader();
      var1.setContextClassLoader(Bootstrap.class.getClassLoader());

      try {
         var0.run();
      } finally {
         var1.setContextClassLoader(var2);
      }
   }

   public static HashMap<Object, ClassLoader> getCorePlugins() {
      return new HashMap<>();
   }
}
