package org.rusherhack.client.impl;

import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.SubscriberBase;

public enum C_00CC {
   ABOVE,
   TOP,
   BOTTOM;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = BindManagerBase.$(":\u00004\u0014>");
      int var10003 = 3 & 4;
      int var10005 = 1;
      ABOVE = new C_00CC();
      var10002 = SubscriberBase.$("\u0013\u0007\u0017");
      var10005 = 2 ^ 3;
      TOP = new C_00CC();
      var10002 = BindManagerBase.$("\u00004\u0016/\r6");
      boolean var3 = true;
      BOTTOM = new C_00CC();
   }

   private static C_00CC[] Д() {
      int var10002 = 1;
      C_00CC[] var10000 = new C_00CC[3];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = ABOVE;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = TOP;
      boolean var3 = true;
      var10000[2] = BOTTOM;
      return var10000;
   }

   C_00CC() {
      int var3 = var2;
      C_00CC var4 = this;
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
