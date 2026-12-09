package org.rusherhack.client.impl;

import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.utils.StringUtils;

public enum C_043C {
   PACKET,
   MOTION,
   JUMP,
   DELAY;

   C_043C() {
      int var3 = var2;
      C_043C var4 = this;
      this(var1, var3);
   }

   private static C_043C[] δ() {
      int var10002 = 1;
      C_043C[] var10000 = new C_043C[4];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = PACKET;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = JUMP;
      boolean var3 = true;
      var10000[2] = MOTION;
      var3 = true;
      var10000[3] = DELAY;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Animation.$("2\\!V'I");
      int var10003 = 2 & 5;
      int var10005 = 1;
      PACKET = new C_043C();
      var10002 = StringUtils.$(".\u0004)\u0001");
      var10005 = 3 & 5;
      JUMP = new C_043C();
      var10002 = Animation.$("/R6T-S");
      boolean var4 = true;
      MOTION = new C_043C();
      var10002 = StringUtils.$("\u0015!\u001d%\b");
      var4 = true;
      DELAY = new C_043C();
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
