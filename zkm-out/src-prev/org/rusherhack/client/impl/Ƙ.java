package org.rusherhack.client.impl;

import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.utils.Timer;

public enum ƙ {
   WHITELIST,
   ALL,
   BLACKLIST;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = CommandProcessingSink.$("3\u00050\n:\u00058\u001a%");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      BLACKLIST = new ƙ();
      var10002 = Timer.$("o\u0002q\u001e}\u0006q\u0019l");
      var10005 = 2 ^ 3;
      WHITELIST = new ƙ();
      var10002 = CommandProcessingSink.$("0\u0005=");
      boolean var3 = true;
      ALL = new ƙ();
   }

   ƙ() {
      int var3 = var2;
      ƙ var4 = this;
      this(var1, var3);
   }

   private static ƙ[] ĵ() {
      int var10002 = 1;
      ƙ[] var10000 = new ƙ[3];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = BLACKLIST;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = WHITELIST;
      boolean var3 = true;
      var10000[2] = ALL;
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
