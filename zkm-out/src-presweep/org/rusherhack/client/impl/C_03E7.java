package org.rusherhack.client.impl;

import org.rusherhack.client.api.utils.ItemUtils;

public enum C_03E7 {
   NONE,
   ENABLED,
   DISABLED;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0016z\u0016p");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      NONE = new C_03E7();
      var10002 = ItemUtils.$("7x3t>s6");
      var10005 = 3 & 5;
      ENABLED = new C_03E7();
      var10002 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u001c|\u000bt\u001ay\u001dq");
      boolean var3 = true;
      DISABLED = new C_03E7();
   }

   C_03E7() {
      int var3 = var2;
      C_03E7 var4 = this;
      this(var1, var3);
   }

   private static C_03E7[] Render$21() {
      int var10002 = 1;
      C_03E7[] var10000 = new C_03E7[3];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = NONE;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = ENABLED;
      boolean var3 = true;
      var10000[2] = DISABLED;
      return var10000;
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
