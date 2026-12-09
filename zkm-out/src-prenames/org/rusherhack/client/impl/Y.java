package org.rusherhack.client.impl;

import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.utils.MathUtils;

public enum y {
   PARTICLE,
   SOUND,
   NORMAL;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = PlayerMessage.$("&\u000e:\f)\r");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      NORMAL = new y();
      var10002 = MathUtils.$("LgNrUePc");
      var10005 = 3 >> 1;
      PARTICLE = new y();
      var10002 = PlayerMessage.$("\u0012'\u0014&\u0005");
      boolean var3 = true;
      SOUND = new y();
   }

   private static y[] Ğ() {
      int var10002 = 1;
      y[] var10000 = new y[3];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = NORMAL;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = PARTICLE;
      boolean var3 = true;
      var10000[2] = SOUND;
      return var10000;
   }

   y() {
      int var3 = var2;
      y var4 = this;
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
