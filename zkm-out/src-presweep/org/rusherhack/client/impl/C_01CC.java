package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.ItemUtils;

public enum C_01CC {
   PACKET,
   NORMAL;

   C_01CC() {
      int var3 = var2;
      C_01CC var4 = this;
      this(var1, var3);
   }

   private static C_01CC[] Щ() {
      int var10002 = 1;
      C_01CC[] var10000 = new C_01CC[2];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = NORMAL;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = PACKET;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = ItemUtils.$("x=d?w>");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      NORMAL = new C_01CC();
      var10002 = RenderContext.$("\u0015K\u0006A\u0000^");
      var10005 = 4 ^ 5;
      PACKET = new C_01CC();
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
