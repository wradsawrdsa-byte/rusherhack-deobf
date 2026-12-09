package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.ElementBase;

public enum ȭ {
   VANILLA,
   NEW_GRIM,
   NCP;

   private static ȭ[] ҫ() {
      int var10002 = 1;
      ȭ[] var10000 = new ȭ[3];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = NEW_GRIM;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = NCP;
      boolean var3 = true;
      var10000[2] = VANILLA;
      return var10000;
   }

   ȭ() {
      int var3 = var2;
      ȭ var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = ElementBase.$("\u000bQ\u0012K\u0002F\fY");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      NEW_GRIM = new ȭ();
      var10002 = ż.ġ("I\u0016W");
      var10005 = 4 ^ 5;
      NCP = new ȭ();
      var10002 = ElementBase.$("B\u0004Z\fX\tU");
      boolean var3 = true;
      VANILLA = new ȭ();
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
