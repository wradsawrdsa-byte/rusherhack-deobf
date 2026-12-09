package org.rusherhack.client.api.ui.window.view;

import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.core.utils.Pair;

public enum SimpleView$VerticalAlignment {
   BOTTOM,
   TOP,
   CENTER;

   private static SimpleView$VerticalAlignment[] Ϊ() {
      int var10002 = 1;
      SimpleView$VerticalAlignment[] var10000 = new SimpleView$VerticalAlignment[3];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = TOP;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = CENTER;
      boolean var3 = true;
      var10000[2] = BOTTOM;
      return var10000;
   }

   SimpleView$VerticalAlignment() {
      int var3 = var2;
      SimpleView$VerticalAlignment var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Pair.$("}\u0007y");
      int var10003 = 2 & 5;
      int var10005 = 1;
      TOP = new SimpleView$VerticalAlignment();
      var10002 = BlockReference.$("\u0014+\u0019:\u0012<");
      var10005 = 2 ^ 3;
      CENTER = new SimpleView$VerticalAlignment();
      var10002 = Pair.$("\nf\u001c}\u0007d");
      boolean var3 = true;
      BOTTOM = new SimpleView$VerticalAlignment();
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
