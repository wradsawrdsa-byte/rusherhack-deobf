package org.rusherhack.client;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.rusherhack.client.impl.ż;
import org.rusherhack.core.animation.Animation;

public final class Ŕ {
   public static final ScheduledThreadPoolExecutor Ŷ;
   public static final ExecutorService Χ;
   public static final ExecutorService Ò;
   private static boolean Ƈ;

   static {
      if (!ɫ()) {
         ζ(true);
      }

      boolean var10002 = true;
      Ò = Executors.newFixedThreadPool(3, new Ͼ(ż.ġ("\u0007r&o0u\u001df6lxP0e")));
      var10002 = true;
      Χ = Executors.newFixedThreadPool(3, new Ͼ(Animation.$("0h\u0011u\u0007o*|\u0001v")));
      boolean var10004 = true;
      Ŷ = new ScheduledThreadPoolExecutor(3, new Ͼ(ż.ġ("\u0007r&o0u\u001df6l")));
      int var10003 = 5 >> 2;
      ScheduledThreadPoolExecutor.setRemoveOnCancelPolicy((5 >> 2 != 0));
   }

   public static Future<?> ľ(Runnable var0) {
      return ExecutorService.submit(var0);
   }

   public static Future<?> Ď(Runnable var0) {
      return ExecutorService.submit(var0);
   }

   public static void ζ(boolean var0) {
      Ƈ = var0;
   }

   public static boolean Ŏ() {
      return Ƈ;
   }

   public static boolean ɫ() {
      boolean var0 = Ŏ();
      return !var0;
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
