package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.core.bind.BindManagerBase;

public enum C_02B3 {
   MACRO,
   ACTIVE,
   UNTIL_MOVE;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = BindManagerBase.$("\u00038\u00162\u0014>");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      ACTIVE = new C_02B3();
      var10002 = EnchantReference.$("d\fe\u000b}\u001d|\rg\u0007");
      var10005 = 4 ^ 5;
      UNTIL_MOVE = new C_02B3();
      var10002 = BindManagerBase.$("6\u00038\u00104");
      boolean var3 = true;
      MACRO = new C_02B3();
   }

   private static C_02B3[] Module_2DCCF9() {
      int var10002 = 1;
      C_02B3[] var10000 = new C_02B3[3];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = ACTIVE;
      var10004 = 3 & 5;
      var10000[3 & 5] = UNTIL_MOVE;
      boolean var3 = true;
      var10000[2] = MACRO;
      return var10000;
   }

   C_02B3() {
      int var3 = var2;
      C_02B3 var4 = this;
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
