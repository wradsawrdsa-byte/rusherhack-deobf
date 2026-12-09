package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;

public enum C_0109 {
   VANILLA,
   ALTERNATE,
   SEQUENTIAL,
   INSTANT;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = BlockReference.$("8\u0016 \u001e\"\u001b/");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      VANILLA = new C_0109();
      var10002 = WindowContentHandlerBase.$("\u0016?\u0014/\u00004\u00113\u00046");
      var10005 = 4 ^ 5;
      SEQUENTIAL = new C_0109();
      var10002 = BlockReference.$("/\u001b:\u0012<\u0019/\u0003+");
      boolean var4 = true;
      ALTERNATE = new C_0109();
      var10002 = WindowContentHandlerBase.$("3\u000b)\u0011;\u000b.");
      var4 = true;
      INSTANT = new C_0109();
   }

   private static C_0109[] Ë() {
      int var10002 = 1;
      C_0109[] var10000 = new C_0109[4];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = VANILLA;
      var10004 = 3 & 5;
      var10000[3 & 5] = SEQUENTIAL;
      boolean var3 = true;
      var10000[2] = ALTERNATE;
      var3 = true;
      var10000[3] = INSTANT;
      return var10000;
   }

   C_0109() {
      int var3 = var2;
      C_0109 var4 = this;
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
