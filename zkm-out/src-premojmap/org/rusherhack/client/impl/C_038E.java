package org.rusherhack.client.impl;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.utils.Pair;

public enum C_038E {
   CRYSTAL,
   CRAPPLE,
   SHIELD,
   GAPPLE;

   public final class_1792 item;

   private static C_038E[] RusherhackImpl23() {
      int var10002 = 1;
      C_038E[] var10000 = new C_038E[4];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = CRYSTAL;
      var10004 = 3 & 5;
      var10000[3 & 5] = GAPPLE;
      boolean var3 = true;
      var10000[2] = CRAPPLE;
      var3 = true;
      var10000[3] = SHIELD;
      return var10000;
   }

   C_038E(class_1792 var3) {
      class_1792 var4 = var3;
      C_038E var5 = this;
      this(var1, var2);
      var5.item = var4;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = ElementBase.$("W\u0017M\u0016@\u0004X");
      int var10003 = 2 & 5;
      int var10005 = 1;
      CRYSTAL = new C_038E(class_1802.field_8301);
      var10002 = Pair.$("\u000fh\u0018y\u0004l");
      var10005 = 5 >> 2;
      GAPPLE = new C_038E(class_1802.field_8367);
      var10002 = ElementBase.$("W\u0017U\u0015D\tQ");
      boolean var4 = true;
      CRAPPLE = new C_038E(class_1802.field_8463);
      var10002 = Pair.$("\u001ba\u0001l\u0004m");
      var4 = true;
      SHIELD = new C_038E(class_1802.field_8255);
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
