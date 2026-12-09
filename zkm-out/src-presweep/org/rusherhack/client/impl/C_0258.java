package org.rusherhack.client.impl;

import org.rusherhack.core.command.argument.StringCapture;

public enum C_0258 {
   HUNGER,
   BOTH,
   HEALTH;

   private static C_0258[] EntityTypeListSetting$4() {
      int var10002 = 1;
      C_0258[] var10000 = new C_0258[3];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = HUNGER;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = HEALTH;
      boolean var3 = true;
      var10000[2] = BOTH;
      return var10000;
   }

   C_0258() {
      int var3 = var2;
      C_0258 var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = StringCapture.$("\u0007\u001a\u0001\b\n\u001d");
      int var10003 = 2 & 5;
      int var10005 = 1;
      HUNGER = new C_0258();
      var10002 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("=]4T!P");
      var10005 = 3 >> 1;
      HEALTH = new C_0258();
      var10002 = StringCapture.$("\r\u0000\u001b\u0007");
      boolean var3 = true;
      BOTH = new C_0258();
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
