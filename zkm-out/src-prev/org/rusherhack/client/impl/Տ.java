package org.rusherhack.client.impl;

import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public enum տ {
   CYLINDER,
   DIAMOND,
   BOX;

   տ() {
      int var3 = var2;
      տ var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = CommandProcessingSink.$("3\u0006)");
      int var10003 = 2 & 5;
      int var10005 = 1;
      BOX = new տ();
      var10002 = PlayerMessage.$("+\u0018$\b&\u0005-\u0013");
      var10005 = 2 ^ 3;
      CYLINDER = new տ();
      var10002 = CommandProcessingSink.$("5\u00000\u0004>\u00075");
      boolean var3 = true;
      DIAMOND = new տ();
   }

   private static տ[] ё() {
      int var10002 = 1;
      տ[] var10000 = new տ[3];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = BOX;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = CYLINDER;
      boolean var3 = true;
      var10000[2] = DIAMOND;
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
