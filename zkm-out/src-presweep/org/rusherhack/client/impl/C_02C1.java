package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_304;
import net.minecraft.class_634;
import net.minecraft.class_746;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.utils.Timer;

public enum C_02C1 {
   JUMP,
   SWING,
   BARITONE,
   ROTATE,
   STATS,
   SNEAK,
   MOVE;

   public final Runnable action;
   private static final Map d = new HashMap(13);

   private static C_02C1[] Ӣ() {
      int var10002 = 1;
      C_02C1[] var10000 = new C_02C1[7];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = JUMP;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = SWING;
      boolean var3 = true;
      var10000[2] = ROTATE;
      var3 = true;
      var10000[3] = SNEAK;
      var3 = true;
      var10000[4] = MOVE;
      var3 = true;
      var10000[5] = STATS;
      var3 = true;
      var10000[6] = BARITONE;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = RenderContext.$("\u000f_\bZ");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      JUMP = new C_02C1(() -> {
         int var2x = RusherhackImpl33.Ӆ();
         if (var2x == 0 || class_746.method_24828()) {
            class_746.method_6043();
         }
      });
      var10002 = RusherhackImpl25.C_0121("T\u0002N\u001b@");
      var10005 = 3 >> 1;
      SWING = new C_02C1(() -> class_746.method_6104(class_1268.field_5808));
      var10002 = RenderContext.$("\u0017E\u0011K\u0011O");
      boolean var7 = true;
      ROTATE = new C_02C1(() -> {
         class_746.method_36454();
         boolean var10005x = true;
         Random var10004 = new Random();
         boolean var10007 = true;
         class_746.method_36456(-180 + (var10004 + Random.nextInt(360)));
      });
      var10002 = RusherhackImpl25.C_0121("T\u001bB\u0014L");
      var7 = true;
      SNEAK = new C_02C1(() -> {
         int var2x = RusherhackImpl33.RusherhackImpl10();
         int var10002x;
         if (!class_304.method_1434()) {
            var10002x = 4 ^ 5;
            int var10004 = 4 ^ 5;
         } else {
            var10002x = 0;
            boolean var3x = true;
         }

         class_304.method_23481((var10002x != 0));
      });
      var10002 = RenderContext.$("\bE\u0013O");
      var7 = true;
      MOVE = new C_02C1(() -> {
         new Random();
         class_304 var10003x = (class_304)List.get(Random.nextInt(List.size()));
         int var10006 = 4 ^ 5;
         class_304.method_23481(true ^ true);
         Timer.reset();
      });
      var10002 = RusherhackImpl25.C_0121("T\u0001F\u0001T");
      var7 = true;
      STATS = new C_02C1(() -> class_634.method_45730(RusherhackImpl25.C_0121("t!f!t")));
      var10002 = RenderContext.$("\u0007K\u0017C\u0011E\u000bO");
      var7 = true;
      BARITONE = new C_02C1(() -> {
         if (org.rusherhack.client.RusherhackImpl49.Ƴ) {
            GlobalsImpl9.Ȧ();
         }
      });
   }

   C_02C1(Runnable var3) {
      Runnable var4 = var3;
      C_02C1 var5 = this;
      this(var1, var2);
      var5.action = var4;
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
