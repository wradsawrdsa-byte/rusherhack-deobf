package org.rusherhack.client;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.core.animation.Animation;

public final class RusherhackImpl43 {
   public static final ScheduledThreadPoolExecutor GlobalsImpl14;
   public static final ExecutorService Χ;
   public static final ExecutorService Render$19;
   private static boolean Rusherhack$146;

   static {
      if (!Rusherhack$97()) {
         C_03B6(true);
      }

      boolean var10002 = true;
      Render$19 = Executors.newFixedThreadPool(3, new Rusherhack$81(RusherhackImpl25.C_0121("\u0007r&o0u\u001df6lxP0e")));
      var10002 = true;
      Χ = Executors.newFixedThreadPool(3, new Rusherhack$81(Animation.$("0h\u0011u\u0007o*|\u0001v")));
      boolean var10004 = true;
      GlobalsImpl14 = new ScheduledThreadPoolExecutor(3, new Rusherhack$81(RusherhackImpl25.C_0121("\u0007r&o0u\u001df6l")));
      int var10003 = 5 >> 2;
      ScheduledThreadPoolExecutor.setRemoveOnCancelPolicy((5 >> 2 != 0));
   }

   public static Future<?> EventImpl10(Runnable var0) {
      return ExecutorService.submit(var0);
   }

   public static Future<?> ListHudElementImpl4(Runnable var0) {
      return ExecutorService.submit(var0);
   }

   public static void C_03B6(boolean var0) {
      Rusherhack$146 = var0;
   }

   public static boolean Rusherhack$53() {
      return Rusherhack$146;
   }

   public static boolean Rusherhack$97() {
      boolean var0 = Rusherhack$53();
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
