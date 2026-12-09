package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.core.utils.MathUtils;

public enum C_0407 {
   ORES,
   LIQUID_MOTION,
   PALETTE;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = MathUtils.$("v]jYrHc");
      int var10003 = 3 & 4;
      int var10005 = 1;
      PALETTE = new C_0407();
      var10002 = EnchantReference.$("~\u0010t\u0011");
      var10005 = 2 ^ 3;
      ORES = new C_0407();
      var10002 = MathUtils.$("jUwIoXyQiHoSh");
      boolean var3 = true;
      LIQUID_MOTION = new C_0407();
   }

   private static C_0407[] ç() {
      int var10002 = 1;
      C_0407[] var10000 = new C_0407[3];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = PALETTE;
      var10004 = 3 & 5;
      var10000[3 & 5] = ORES;
      boolean var3 = true;
      var10000[2] = LIQUID_MOTION;
      return var10000;
   }

   C_0407() {
      int var3 = var2;
      C_0407 var4 = this;
      this(var1, var3);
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
