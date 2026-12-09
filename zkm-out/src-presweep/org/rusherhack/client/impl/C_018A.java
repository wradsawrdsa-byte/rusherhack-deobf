package org.rusherhack.client.impl;

import org.rusherhack.core.utils.MathUtils;

public enum C_018A {
   WHITELIST,
   ALL,
   BLACKLIST;

   private static C_018A[] ArgImpl2() {
      int var10002 = 1;
      C_018A[] var10000 = new C_018A[3];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = ALL;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = WHITELIST;
      boolean var3 = true;
      var10000[2] = BLACKLIST;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("t\u0014y");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      ALL = new C_018A();
      var10002 = MathUtils.$("qToHcPoOr");
      var10005 = 4 ^ 5;
      WHITELIST = new C_018A();
      var10002 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("w\u0014t\u001b~\u0014|\u000ba");
      boolean var3 = true;
      BLACKLIST = new C_018A();
   }

   C_018A() {
      int var3 = var2;
      C_018A var4 = this;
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
