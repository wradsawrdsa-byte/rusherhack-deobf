package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;

public enum C_045C {
   LINES,
   QUADS;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = WindowContentHandlerBase.$("6\f4\u0000)");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      LINES = new C_045C();
      var10002 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("I Y1K");
      var10005 = 3 & 5;
      QUADS = new C_045C();
   }

   C_045C() {
      int var3 = var2;
      C_045C var4 = this;
      this(var1, var3);
   }

   private static C_045C[] Module_D18B59() {
      int var10002 = 1;
      C_045C[] var10000 = new C_045C[2];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = LINES;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = QUADS;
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
