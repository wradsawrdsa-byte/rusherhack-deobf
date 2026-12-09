package org.rusherhack.client.impl;

import java.util.Comparator;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.core.animation.Animation;

public enum C_043F {
   ALPHABETICAL,
   DISTANCE_CLOSEST,
   LEXICOGRAPHICAL,
   DISTANCE_FURTHEST,
   NONE;

   public final Comparator<Ř> comparator;

   private static C_043F[] Ӵ() {
      int var10002 = 1;
      C_043F[] var10000 = new C_043F[5];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = LEXICOGRAPHICAL;
      var10004 = 3 & 5;
      var10000[3 & 5] = ALPHABETICAL;
      boolean var3 = true;
      var10000[2] = DISTANCE_CLOSEST;
      var3 = true;
      var10000[3] = DISTANCE_FURTHEST;
      var3 = true;
      var10000[4] = NONE;
      return var10000;
   }

   C_043F(Comparator<Ř> var3) {
      Comparator var4 = var3;
      C_043F var5 = this;
      this(var1, var2);
      var5.comparator = var4;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Animation.$("Q'E+^-Z0\\2U+^#Q");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      LEXICOGRAPHICAL = new C_043F(Comparator.comparingDouble(var0x -> -ListHudElement$ListItem.getWidth()));
      var10002 = BlockReference.$("\u0016\"\u0007&\u0016,\u0012:\u001e-\u0016\"");
      var10005 = 3 & 5;
      ALPHABETICAL = new C_043F(Comparator.comparing(ListHudElement$ListItem::toString));
      var10002 = Animation.$("&T1I#S!X=^.R1X1I");
      boolean var5 = true;
      DISTANCE_CLOSEST = new C_043F(Comparator.comparingDouble(Ř::Rusherhack$30));
      var10002 = BlockReference.$("*\u001e=\u0003/\u0019-\u00121\u0011;\u0005:\u001f+\u0004:");
      var5 = true;
      DISTANCE_FURTHEST = new C_043F(Comparator.comparingDouble(var0x -> -Ř.Rusherhack$30()));
      var10002 = Animation.$(",R,X");
      var5 = true;
      NONE = new C_043F(null);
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
