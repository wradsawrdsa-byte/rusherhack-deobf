package org.rusherhack.client.api.ui.window;

import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.utils.Pair;

public enum WindowHandlerBase$WindowSide {
   BOTTOM,
   RIGHT,
   LEFT,
   TOP;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = ItemUtils.$("z7p&");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      LEFT = new WindowHandlerBase$WindowSide();
      var10002 = Pair.$("}\u0007y");
      var10005 = 2 ^ 3;
      TOP = new WindowHandlerBase$WindowSide();
      var10002 = ItemUtils.$(" \u007f5~&");
      boolean var4 = true;
      RIGHT = new WindowHandlerBase$WindowSide();
      var10002 = Pair.$("\nf\u001c}\u0007d");
      var4 = true;
      BOTTOM = new WindowHandlerBase$WindowSide();
   }

   private static WindowHandlerBase$WindowSide[] Պ() {
      int var10002 = 1;
      WindowHandlerBase$WindowSide[] var10000 = new WindowHandlerBase$WindowSide[4];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = LEFT;
      var10004 = 3 & 5;
      var10000[3 & 5] = TOP;
      boolean var3 = true;
      var10000[2] = RIGHT;
      var3 = true;
      var10000[3] = BOTTOM;
      return var10000;
   }

   WindowHandlerBase$WindowSide() {
      int var3 = var2;
      WindowHandlerBase$WindowSide var4 = this;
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
