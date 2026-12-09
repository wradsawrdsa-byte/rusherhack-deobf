package org.rusherhack.client.impl;

import org.rusherhack.core.command.exceptions.DispatchException;

public enum C_014A {
   STATIC,
   DYNAMIC;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = DispatchException.$(".\u001f$\u0007'\u000f)");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      DYNAMIC = new C_014A();
      var10002 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("CKQKY\\");
      var10005 = 3 & 5;
      STATIC = new C_014A();
   }

   private static C_014A[] C_057F() {
      int var10002 = 1;
      C_014A[] var10000 = new C_014A[2];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = DYNAMIC;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = STATIC;
      return var10000;
   }

   C_014A() {
      int var3 = var2;
      C_014A var4 = this;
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
