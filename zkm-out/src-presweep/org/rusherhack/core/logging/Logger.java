package org.rusherhack.core.logging;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.logging.output.FileOutput;

public abstract class Logger implements ILogger {
   public final List<ILog> outputs;
   private final String ț;
   private final ILogger Rusherhack$86;
   private static String[] Ν;
   private static final Map i = new HashMap(13);

   @Override
   public ILogger getParent() {
      return this.Rusherhack$86;
   }

   @Override
   public void info(String var1) {
      String[] var4 = BindSetting$2();
      String var10 = var1;
      Logger var11 = this;
      if (var11.Rusherhack$86 != null) {
         PlayerInput.$("fPN(\u001dPN");
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 3 ^ 3;
         boolean var10006 = true;
         ((Object[])var10004)[var11] = (int)getName();
         int var10007 = 5 >> 2;
         var10002[5 >> 2] = var10;
         Object[] var9 = var10002;
         ILog.info(String.format((String)var10002, var9));
      } else {
         List.forEach(var1x -> lambda$info$0(var10, (ILog)var1x));
      }
   }

   public Logger(String var1, ILogger var2, Path var3) {
      Path var4 = var3;
      Logger var5 = this;
      super();
      var5.outputs = new ArrayList<>();
      var5.ț = var1;
      var5.Rusherhack$86 = var2;
      if (var4 != null) {
         List.add(new FileOutput(var4));
      }
   }

   @Deprecated
   public void log(String var1) {
   }

   @Override
   public void debug(String var1) {
      String[] var4 = BindSetting$2();
      String var10 = var1;
      Logger var11 = this;
      if (var11.Rusherhack$86 != null) {
         WindowContentHandlerBase.$("!`\t\u0018Z`\t");
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 3 & 4;
         boolean var10006 = true;
         ((Object[])var10004)[var11] = (int)getName();
         int var10007 = 2 ^ 3;
         var10002[2 ^ 3] = var10;
         Object[] var9 = var10002;
         ILog.debug(String.format((String)var10002, var9));
      } else {
         List.forEach(var1x -> lambda$debug$3(var10, (ILog)var1x));
      }
   }

   @Override
   public void warn(String var1) {
      String var9 = var1;
      Logger var10 = this;
      if (var10.Rusherhack$86 != null) {
         WindowContentHandlerBase.$("!`\t\u0018Z`\t");
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 5 >> 3;
         boolean var10006 = true;
         ((Object[])var10004)[var10] = (int)getName();
         int var10007 = 5 >> 2;
         var10002[5 >> 2] = var9;
         Object[] var8 = var10002;
         ILog.warn(String.format((String)var10002, var8));
      } else {
         List.forEach(var1x -> lambda$warn$1(var9, (ILog)var1x));
      }
   }

   public Logger(String var1) {
      String var2 = var1;
      Logger var3 = this;
      this(var2, (Path)null);
   }

   @Override
   public String getName() {
      return this.ț;
   }

   @Override
   public void error(String var1) {
      String[] var4 = BindSetting$2();
      String var10 = var1;
      Logger var11 = this;
      if (var11.Rusherhack$86 != null) {
         PlayerInput.$("fPN(\u001dPN");
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 3 ^ 3;
         boolean var10006 = true;
         ((Object[])var10004)[var11] = (int)getName();
         int var10007 = 3 >> 1;
         var10002[3 >> 1] = var10;
         Object[] var9 = var10002;
         ILog.error(String.format((String)var10002, var9));
      } else {
         List.forEach(var1x -> lambda$error$2(var10, (ILog)var1x));
      }
   }

   public Logger(String var1, ILogger var2) {
      ILogger var3 = var2;
      var2 = this;
      this(var1, var3, null);
   }

   public Logger(String var1, Path var2) {
      Path var3 = var2;
      Logger var4 = this;
      this(var1, null, var3);
   }

   public static void յ(String[] var0) {
      Ν = var0;
   }

   public static String[] BindSetting$2() {
      return Ν;
   }

   static {
      String[] var10000 = new String[4];
      յ(var10000);
   }

   private static String b(byte[] var0) {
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
