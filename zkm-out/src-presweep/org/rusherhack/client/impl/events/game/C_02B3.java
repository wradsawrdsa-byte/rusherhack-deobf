package org.rusherhack.client.impl.events.game;

import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.core.bind.BindManagerBase;

public enum C_02B3 {
   WATER,
   ENTITY,
   BLOCK;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = BindManagerBase.$("\u00075\u00162\u0016\"");
      int var10003 = 2 & 5;
      int var10005 = 1;
      ENTITY = new C_02B3();
      var10002 = ItemReference.$("4d9k=");
      var10005 = 2 ^ 3;
      BLOCK = new C_02B3();
      var10002 = BindManagerBase.$(",\u0003/\u0007)");
      boolean var3 = true;
      WATER = new C_02B3();
   }

   private static C_02B3[] Է() {
      int var10002 = 1;
      C_02B3[] var10000 = new C_02B3[3];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = ENTITY;
      var10004 = 3 & 5;
      var10000[3 & 5] = BLOCK;
      boolean var3 = true;
      var10000[2] = WATER;
      return var10000;
   }

   C_02B3() {
      int var3 = var2;
      C_02B3 var4 = this;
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
