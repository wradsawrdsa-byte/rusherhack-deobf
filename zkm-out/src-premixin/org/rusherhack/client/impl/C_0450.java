package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;

public enum C_0450 {
   DOWN,
   BOBBLE,
   GLIDE;

   private static C_0450[] Module_2A3B58() {
      int var10002 = 1;
      C_0450[] var10000 = new C_0450[3];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = GLIDE;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = DOWN;
      boolean var3 = true;
      var10000[2] = BOBBLE;
      return var10000;
   }

   C_0450() {
      int var3 = var2;
      C_0450 var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = WindowViewHandlerBase.$(".U ],");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      GLIDE = new C_0450();
      var10002 = WindowContentHandlerBase.$("\u00015\u00124");
      var10005 = 5 >> 2;
      DOWN = new C_0450();
      var10002 = WindowViewHandlerBase.$("[&[+U,");
      boolean var3 = true;
      BOBBLE = new C_0450();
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
