package org.rusherhack.client.impl;

import org.rusherhack.core.utils.MathUtils;

public enum C_022A {
   ENTITY,
   VANILLA,
   STRAFE,
   GROUND_STRAFE,
   ON_GROUND;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = RusherhackImpl31.p("\u0019\u0016\u0018\u0003\f\u0007");
      int var10003 = 3 & 4;
      int var10005 = 1;
      STRAFE = new C_022A();
      var10002 = MathUtils.$("iRy[tSsRb");
      var10005 = 5 >> 2;
      ON_GROUND = new C_022A();
      var10002 = RusherhackImpl31.p("\u0005\u0018\r\u001f\f\u000e\u001d\u0019\u0016\u0018\u0003\f\u0007");
      boolean var5 = true;
      GROUND_STRAFE = new C_022A();
      var10002 = MathUtils.$("p]hUjPg");
      var5 = true;
      VANILLA = new C_022A();
      var10002 = RusherhackImpl31.p("\u000f\f\u001e\u000b\u001e\u001b");
      var5 = true;
      ENTITY = new C_022A();
   }

   C_022A() {
      int var3 = var2;
      C_022A var4 = this;
      this(var1, var3);
   }

   private static C_022A[] C_015E() {
      int var10002 = 1;
      C_022A[] var10000 = new C_022A[5];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = STRAFE;
      var10004 = 3 & 5;
      var10000[3 & 5] = ON_GROUND;
      boolean var3 = true;
      var10000[2] = GROUND_STRAFE;
      var3 = true;
      var10000[3] = VANILLA;
      var3 = true;
      var10000[4] = ENTITY;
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
