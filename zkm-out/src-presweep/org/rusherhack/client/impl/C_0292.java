package org.rusherhack.client.impl;

import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public enum C_0292 {
   VANILLA,
   NCP,
   NEW_GRIM,
   GRIM;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = CommandProcessingSink.$("\u00074\u001e.\u000e#\u0000<");
      int var10003 = 2 & 5;
      int var10005 = 1;
      NEW_GRIM = new C_0292();
      var10002 = StringCapture.$("\b\u001d\u0006\u0002");
      var10005 = 3 >> 1;
      GRIM = new C_0292();
      var10002 = CommandProcessingSink.$("?\n!");
      boolean var4 = true;
      NCP = new C_0292();
      var10002 = StringCapture.$("\u0019\u000e\u0001\u0006\u0003\u0003\u000e");
      var4 = true;
      VANILLA = new C_0292();
   }

   private static C_0292[] Rusherhack$113() {
      int var10002 = 1;
      C_0292[] var10000 = new C_0292[4];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = NEW_GRIM;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = GRIM;
      boolean var3 = true;
      var10000[2] = NCP;
      var3 = true;
      var10000[3] = VANILLA;
      return var10000;
   }

   C_0292() {
      int var3 = var2;
      C_0292 var4 = this;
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
