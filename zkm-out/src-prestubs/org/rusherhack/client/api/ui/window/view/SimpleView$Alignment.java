package org.rusherhack.client.api.ui.window.view;

import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.context.ContextAction;

public enum SimpleView$Alignment {
   LEFT,
   CENTER,
   RIGHT;

   private static SimpleView$Alignment[] C_0567() {
      int var10002 = 1;
      SimpleView$Alignment[] var10000 = new SimpleView$Alignment[3];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = LEFT;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = CENTER;
      boolean var3 = true;
      var10000[2] = RIGHT;
      return var10000;
   }

   SimpleView$Alignment() {
      int var3 = var2;
      SimpleView$Alignment var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = WindowViewHandlerBase.$("U,_=");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      LEFT = new SimpleView$Alignment();
      var10002 = ContextAction.$("j4g%l#");
      var10005 = 2 ^ 3;
      CENTER = new SimpleView$Alignment();
      var10002 = WindowViewHandlerBase.$(";P.Q=");
      boolean var3 = true;
      RIGHT = new SimpleView$Alignment();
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
