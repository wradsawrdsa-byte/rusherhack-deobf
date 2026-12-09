package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.RenderContext;

public enum C_04D7 {
   VERTICAL,
   HORIZONTAL;

   private static C_04D7[] C_0578() {
      int var10002 = 1;
      C_04D7[] var10000 = new C_04D7[2];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = VERTICAL;
      var10004 = 3 & 5;
      var10000[3 & 5] = HORIZONTAL;
      return var10000;
   }

   C_04D7() {
      int var3 = var2;
      C_04D7 var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = RusherhackImpl38.U("IcMrVe^j");
      int var10003 = 2 & 5;
      int var10005 = 1;
      VERTICAL = new C_04D7();
      var10002 = RenderContext.$("\rE\u0017C\u001fE\u000b^\u0004F");
      var10005 = 4 ^ 5;
      HORIZONTAL = new C_04D7();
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
