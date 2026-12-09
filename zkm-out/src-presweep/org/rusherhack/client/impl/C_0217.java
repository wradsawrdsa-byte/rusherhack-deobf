package org.rusherhack.client.impl;

import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.objects.PlayerMessage;

public enum C_0217 {
   FURTHEST,
   HIGHEST,
   LOWEST;

   private static C_0217[] ÿ() {
      int var10002 = 1;
      C_0217[] var10000 = new C_0217[3];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = FURTHEST;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = LOWEST;
      boolean var3 = true;
      var10000[2] = HIGHEST;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = InputBuilder.$("r|f}|lg}");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      FURTHEST = new C_0217();
      var10002 = PlayerMessage.$("$\u000e?\u0004;\u0015");
      var10005 = 5 >> 2;
      LOWEST = new C_0217();
      var10002 = InputBuilder.$("a}n|lg}");
      boolean var3 = true;
      HIGHEST = new C_0217();
   }

   C_0217() {
      int var3 = var2;
      C_0217 var4 = this;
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
