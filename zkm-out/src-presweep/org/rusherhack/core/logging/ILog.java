package org.rusherhack.core.logging;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import net.minecraft.class_151;

public interface ILog {
   String SEPARATOR = null;
   Map g = new HashMap(13);

   default void info(String var1, Object... var2) {
      String var11 = var1;
      Object[] var9 = var2;
      String var10 = var11;
      LogRecord var12 = Ջ(Level.INFO, var10, var9);
      info(LogFormatter.format(var12));
   }

   void debug(String var1);

   void info(String var1);

   void warn(String var1);

   @Deprecated
   default void debug(String var1, boolean var2) {
      String[] var5 = Logger.BindSetting$2();
      String var6 = var1;
      ILog var7 = this;
      if (var5 != null) {
         if (var2) {
            String var10001 = "--------------------------------------------------------------";
            debug("--------------------------------------------------------------");
            debug((String)var7);
            debug(var6);
            return;
         }

         debug(var6);
      }
   }

   private static LogRecord Ջ(Level var0, String var1, Object... var2) {
      Object[] var11 = var2;
      Level var13 = var0;
      LogRecord var12 = new LogRecord(var13, var1);
      if (var11.length > 0) {
         int var10001 = var11.length;
         int var10002 = 5 >> 2;
         int var10004 = 5 >> 2;
         if (var11[var10001 - var10002] instanceof Throwable) {
            var10002 = var11.length;
            int var10005 = 4 ^ 5;
            LogRecord.setThrown((Throwable)var11[var10002 - (4 ^ 5)]);
            var10001 = 3 ^ 3;
            int var10003 = 1;
            var10003 = var11.length;
            int var10006 = 3 >> 1;
            int var9 = var10003 - (3 >> 1);
            int var10 = var10001;
            var11 = Arrays.copyOfRange(var11, var10, var9);
         }
      }

      LogRecord.setParameters(var11);
      return var12;
   }

   default void debug(String var1, Object... var2) {
      String var11 = var1;
      Object[] var9 = var2;
      String var10 = var11;
      LogRecord var12 = Ջ(Level.FINE, var10, var9);
      debug(LogFormatter.format(var12));
   }

   default void error(String var1, Object... var2) {
      String var11 = var1;
      Object[] var9 = var2;
      String var10 = var11;
      LogRecord var12 = Ջ(Level.SEVERE, var10, var9);
      error(LogFormatter.format(var12));
   }

   @Deprecated
   default void info(String var1, boolean var2) {
      String[] var5 = Logger.BindSetting$2();
      String var6 = var1;
      ILog var7 = this;
      if (var5 != null) {
         if (var2) {
            String var10001 = "--------------------------------------------------------------";
            info("--------------------------------------------------------------");
            info((String)var7);
            info(var6);
            return;
         }

         info(var6);
      }
   }

   @Deprecated
   default void warn(String var1, boolean var2) {
      String[] var5 = Logger.BindSetting$2();
      String var6 = var1;
      ILog var7 = this;
      if (var5 != null) {
         if (var2) {
            String var10001 = "--------------------------------------------------------------";
            warn("--------------------------------------------------------------");
            warn((String)var7);
            warn(var6);
            return;
         }

         warn(var6);
      }
   }

   @Deprecated
   default void error(String var1, boolean var2) {
      String[] var5 = Logger.BindSetting$2();
      String var6 = var1;
      ILog var7 = this;
      if (var5 != null) {
         if (var2) {
            String var10001 = "--------------------------------------------------------------";
            error("--------------------------------------------------------------");
            error((String)var7);
            error(var6);
            return;
         }

         error(var6);
      }
   }

   default void warn(String var1, Object... var2) {
      String var11 = var1;
      Object[] var9 = var2;
      String var10 = var11;
      LogRecord var12 = Ջ(Level.WARNING, var10, var9);
      warn(LogFormatter.format(var12));
   }

   void error(String var1);

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2 = 0;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5 = 0;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
