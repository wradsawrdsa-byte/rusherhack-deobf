package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;

public enum C_045F {
   ANGLE,
   HEALTH,
   DISTANCE;

   C_045F() {
      int var3 = var2;
      C_045F var4 = this;
      this(var1, var3);
   }

   private static C_045F[] Rusherhack$44() {
      int var10002 = 1;
      C_045F[] var10000 = new C_045F[3];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = ANGLE;
      var10004 = 3 & 5;
      var10000[3 & 5] = DISTANCE;
      boolean var3 = true;
      var10000[2] = HEALTH;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Á.Ӿ("\u0016\t\u0010\u000b\u0012");
      int var10003 = 3 & 4;
      int var10005 = 1;
      ANGLE = new C_045F();
      var10002 = WindowContentHandlerBase.$("\u00013\u0016.\u00044\u0006?");
      var10005 = 5 >> 2;
      DISTANCE = new C_045F();
      var10002 = Á.Ӿ("\u000f\u0012\u0006\u001b\u0013\u001f");
      boolean var3 = true;
      HEALTH = new C_045F();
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
