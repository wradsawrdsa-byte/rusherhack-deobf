package org.rusherhack.core.logging;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import org.rusherhack.client.api.ui.ElementBase;

public final class LogFormatter extends Formatter {
   public static LogFormatter INSTANCE = new LogFormatter();

   @Override
   public String format(LogRecord var1) {
      String var7 = formatMessage(var1);
      String var5 = "";
      if (LogRecord.getThrown() != null) {
         StringWriter var13 = new StringWriter();
         PrintWriter var4 = new PrintWriter(var13);
         PrintWriter.println();
         LogRecord.getThrown();
         Throwable.printStackTrace(var4);
         PrintWriter.close();
         var5 = StringWriter.toString();
      }

      String var10002 = ElementBase.$("`g`g");
      int var10005 = 1;
      Object[] var10003 = new Object[2];
      var10005 = true;
      var10005 = 2 & 5;
      int var10007 = 1;
      var10003[var10005] = var7;
      var10007 = 3 >> 1;
      var10003[3 >> 1] = var5;
      Object[] var12 = var10003;
      return String.format(var10002, var12);
   }

   @Override
   public String formatMessage(LogRecord var1) {
      LogRecord var2 = var1;
      LogFormatter var3 = this;
      return var3.formatMessage(var2);
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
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
