package org.rusherhack.client.impl.events.game;

import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.render.RenderImpl7;

public enum C_0247 {
   RAINSNOW,
   THUNDER;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = BlockReference.$("\u0005/\u001e \u0004 \u00189");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      RAINSNOW = new C_0247();
      var10002 = RenderImpl7.C_022D("KXJ^[UM");
      var10005 = 3 >> 1;
      THUNDER = new C_0247();
   }

   private static C_0247[] Rusherhack$6() {
      int var10002 = 1;
      C_0247[] var10000 = new C_0247[2];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = RAINSNOW;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = THUNDER;
      return var10000;
   }

   C_0247() {
      int var3 = var2;
      C_0247 var4 = this;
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
