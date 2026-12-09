package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.utils.Timer;

public enum C_027A {
   FADE,
   SLIDE,
   STATIC;

   C_027A() {
      int var3 = var2;
      C_027A var4 = this;
      this(var1, var3);
   }

   private static C_027A[] Ż() {
      int var10002 = 1;
      C_027A[] var10000 = new C_027A[3];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = STATIC;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = SLIDE;
      boolean var3 = true;
      var10000[2] = FADE;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = ElementBase.$("\u0016@\u0004@\fW");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      STATIC = new C_027A();
      var10002 = Timer.$("k\u0006q\u000e}");
      var10005 = 3 >> 1;
      SLIDE = new C_027A();
      var10002 = ElementBase.$("\u0003U\u0001Q");
      boolean var3 = true;
      FADE = new C_027A();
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
