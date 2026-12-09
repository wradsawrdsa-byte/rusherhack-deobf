package org.rusherhack.client.impl;

import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.notification.type.Notification;

public enum C_025F {
   OFF,
   PULL,
   PUT;

   private static C_025F[] Module_249EE9() {
      int var10002 = 1;
      C_025F[] var10000 = new C_025F[3];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = PULL;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = PUT;
      boolean var3 = true;
      var10000[2] = OFF;
      return var10000;
   }

   C_025F() {
      int var3 = var2;
      C_025F var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Notification.$("\bv\u0014o");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      PULL = new C_025F();
      var10002 = StringCapture.$("\u001f\u001a\u001b");
      var10005 = 2 ^ 3;
      PUT = new C_025F();
      var10002 = Notification.$("l\u001ee");
      boolean var3 = true;
      OFF = new C_025F();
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
