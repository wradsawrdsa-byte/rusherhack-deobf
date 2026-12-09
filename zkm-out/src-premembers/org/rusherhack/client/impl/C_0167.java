package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.RenderContext;

public enum C_0167 {
   MD5,
   DERP,
   MORSE_CODE,
   NHACK,
   REVERSE,
   CLASSIC,
   L33T,
   UWU,
   BRAILLE;

   C_0167() {
      int var3 = var2;
      C_0167 var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = RusherhackImpl31.p("\f\u0002\u0003\t\t");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      NHACK = new C_0167();
      var10002 = RenderContext.$("I\tK\u0016Y\fI");
      var10005 = 2 ^ 3;
      CLASSIC = new C_0167();
      var10002 = RusherhackImpl31.p("\u000e\u0007\u0018\u0012");
      boolean var9 = true;
      DERP = new C_0167();
      var10002 = RenderContext.$("H\u0017K\fF\tO");
      var9 = true;
      BRAILLE = new C_0167();
      var10002 = RusherhackImpl31.p("\u0007\r\u0018\u0011\u000f\u001d\t\r\u000e\u0007");
      var9 = true;
      MORSE_CODE = new C_0167();
      var10002 = RenderContext.$("\t9v^");
      var9 = true;
      L33T = new C_0167();
      var10002 = RusherhackImpl31.p("\u0010\u000f\u0014\u000f\u0010\u0019\u0007");
      var9 = true;
      REVERSE = new C_0167();
      var10002 = RenderContext.$("G\u0001?");
      var9 = true;
      MD5 = new C_0167();
      var10002 = RusherhackImpl31.p("\u0017\u001d\u0017");
      var9 = true;
      UWU = new C_0167();
   }

   private static C_0167[] Module_425F2B() {
      int var10002 = 1;
      C_0167[] var10000 = new C_0167[9];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = NHACK;
      var10004 = 3 & 5;
      var10000[3 & 5] = CLASSIC;
      boolean var3 = true;
      var10000[2] = DERP;
      var3 = true;
      var10000[3] = BRAILLE;
      var3 = true;
      var10000[4] = MORSE_CODE;
      var3 = true;
      var10000[5] = L33T;
      var3 = true;
      var10000[6] = REVERSE;
      var3 = true;
      var10000[7] = MD5;
      var3 = true;
      var10000[8] = UWU;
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
