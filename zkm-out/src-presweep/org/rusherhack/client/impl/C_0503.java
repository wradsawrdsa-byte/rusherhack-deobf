package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.utils.Pair;

public enum C_0503 {
   COMBINED,
   DIFFERENTIATE,
   SEPARATED,
   OFF;

   C_0503() {
      int var3 = var2;
      C_0503 var4 = this;
      this(var1, var3);
   }

   private static C_0503[] Ƌ() {
      int var10002 = 1;
      C_0503[] var10000 = new C_0503[4];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = OFF;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = SEPARATED;
      boolean var3 = true;
      var10000[2] = COMBINED;
      var3 = true;
      var10000[3] = DIFFERENTIATE;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = ElementBase.$("[\u0003R");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      OFF = new C_0503();
      var10002 = Pair.$("z\ry\t{\t}\rm");
      var10005 = 4 ^ 5;
      SEPARATED = new C_0503();
      var10002 = ElementBase.$("\u0006[\bV\fZ\u0000P");
      boolean var4 = true;
      COMBINED = new C_0503();
      var10002 = Pair.$("m\u0001o\u000el\u001al\u0006}\u0001h\u001cl");
      var4 = true;
      DIFFERENTIATE = new C_0503();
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
