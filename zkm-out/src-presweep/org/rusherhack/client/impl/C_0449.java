package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.ItemUtils;

public enum C_0449 {
   SLIDE_RIGHT,
   SLIDE_UP,
   OFF;

   C_0449() {
      int var3 = var2;
      C_0449 var4 = this;
      this(var1, var3);
   }

   private static C_0449[] Ě() {
      int var10002 = 1;
      C_0449[] var10000 = new C_0449[3];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = OFF;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = SLIDE_UP;
      boolean var3 = true;
      var10000[2] = SLIDE_RIGHT;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = WindowContentHandlerBase.$("5\u0003<");
      int var10003 = 3 & 4;
      int var10005 = 1;
      OFF = new C_0449();
      var10002 = ItemUtils.$("e>\u007f6s-c\"");
      var10005 = 2 ^ 3;
      SLIDE_UP = new C_0449();
      var10002 = WindowContentHandlerBase.$(")\t3\u0001?\u001a(\f=\r.");
      boolean var3 = true;
      SLIDE_RIGHT = new C_0449();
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
