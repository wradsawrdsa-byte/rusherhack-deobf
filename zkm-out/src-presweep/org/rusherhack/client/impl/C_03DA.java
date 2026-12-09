package org.rusherhack.client.impl;

import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public enum C_03DA {
   PLAYER,
   VOID,
   SKY;

   C_03DA() {
      int var3 = var2;
      C_03DA var4 = this;
      this(var1, var3);
   }

   private static C_03DA[] Ϡ() {
      int var10002 = 1;
      C_03DA[] var10000 = new C_03DA[3];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = VOID;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = SKY;
      boolean var3 = true;
      var10000[2] = PLAYER;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = CommandProcessingSink.$("\u001f>\u00005");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      VOID = new C_03DA();
      var10002 = BindManagerBase.$("(\t\"");
      var10005 = 3 & 5;
      SKY = new C_03DA();
      var10002 = CommandProcessingSink.$("\u0019=\b(\f#");
      boolean var3 = true;
      PLAYER = new C_03DA();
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
