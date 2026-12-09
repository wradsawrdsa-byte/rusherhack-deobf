package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.InputBuilder;

public enum C_01D4 {
   BLACKLIST,
   ALL,
   WHITELIST;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = WindowViewHandlerBase.$("(U%");
      int var10003 = 2 & 5;
      int var10005 = 1;
      ALL = new C_01D4();
      var10002 = InputBuilder.$("kxhwbx`g}");
      var10005 = 2 ^ 3;
      BLACKLIST = new C_01D4();
      var10002 = WindowViewHandlerBase.$(">Q M,U J=");
      boolean var3 = true;
      WHITELIST = new C_01D4();
   }

   C_01D4() {
      int var3 = var2;
      C_01D4 var4 = this;
      this(var1, var3);
   }

   private static C_01D4[] ColorSetting$3() {
      int var10002 = 1;
      C_01D4[] var10000 = new C_01D4[3];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = ALL;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = BLACKLIST;
      boolean var3 = true;
      var10000[2] = WHITELIST;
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
