package org.newsclub.net.unix;

public final class StackTraceUtil {
   private StackTraceUtil() {
      throw new IllegalStateException("No instances");
   }

   public static void printStackTrace(Throwable var0) {
      var0.printStackTrace();
   }

   public static void printStackTraceSevere(Throwable var0) {
      var0.printStackTrace();
   }
}
