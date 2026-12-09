package org.rusherhack.client.api.feature.hud;

import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.utils.Pair;

public enum HudElement$SnapPoint {
   TOP_RIGHT,
   BOTTOM_LEFT,
   BOTTOM_RIGHT,
   TOP_CENTER,
   TOP_LEFT;

   public final double x;
   public final double y;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Pair.$("\u001cf\u0018v\u0004l\u000e}");
      int var10003 = 3 & 4;
      int var10005 = 1;
      TOP_LEFT = new HudElement$SnapPoint(0.0, 0.0);
      var10002 = ElementBase.$("\u0011[\u0015K\u0006Q\u000b@\u0000F");
      var10005 = 5 >> 2;
      TOP_CENTER = new HudElement$SnapPoint(0.5, 0.0);
      var10002 = Pair.$("}\u0007y\u0017{\u0001n\u0000}");
      boolean var5 = true;
      TOP_RIGHT = new HudElement$SnapPoint(1.0, 0.0);
      var10002 = ElementBase.$("V\n@\u0011[\bK\tQ\u0003@");
      var5 = true;
      BOTTOM_LEFT = new HudElement$SnapPoint(0.0, 1.0);
      var10002 = Pair.$("\nf\u001c}\u0007d\u0017{\u0001n\u0000}");
      var5 = true;
      BOTTOM_RIGHT = new HudElement$SnapPoint(1.0, 1.0);
   }

   private static HudElement$SnapPoint[] մ() {
      int var10002 = 1;
      HudElement$SnapPoint[] var10000 = new HudElement$SnapPoint[5];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = TOP_LEFT;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = TOP_CENTER;
      boolean var3 = true;
      var10000[2] = TOP_RIGHT;
      var3 = true;
      var10000[3] = BOTTOM_LEFT;
      var3 = true;
      var10000[4] = BOTTOM_RIGHT;
      return var10000;
   }

   HudElement$SnapPoint(double var3, double var5) {
      int var7 = var2;
      HudElement$SnapPoint var8 = this;
      this(var1, var7);
      var8.x = var3;
      var8.y = var5;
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
