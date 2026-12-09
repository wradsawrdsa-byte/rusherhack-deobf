package org.rusherhack.client.api.feature.hud;

import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.utils.Pair;

public enum HudElement$Alignment {
   TOP_RIGHT,
   BOTTOM_LEFT,
   BOTTOM_RIGHT,
   TOP_LEFT,
   TOP_CENTER;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Pair.$("\u001cf\u0018v\u0004l\u000e}");
      int var10003 = 2 & 5;
      int var10005 = 1;
      TOP_LEFT = new HudElement$Alignment();
      var10002 = PlayerInput.$("!r%b6x;i0o");
      var10005 = 3 & 5;
      TOP_CENTER = new HudElement$Alignment();
      var10002 = Pair.$("}\u0007y\u0017{\u0001n\u0000}");
      boolean var5 = true;
      TOP_RIGHT = new HudElement$Alignment();
      var10002 = PlayerInput.$("\u007f:i!r8b9x3i");
      var5 = true;
      BOTTOM_LEFT = new HudElement$Alignment();
      var10002 = Pair.$("\nf\u001c}\u0007d\u0017{\u0001n\u0000}");
      var5 = true;
      BOTTOM_RIGHT = new HudElement$Alignment();
   }

   HudElement$Alignment() {
      int var3 = var2;
      HudElement$Alignment var4 = this;
      this(var1, var3);
   }

   private static HudElement$Alignment[] ϭ() {
      int var10002 = 1;
      HudElement$Alignment[] var10000 = new HudElement$Alignment[5];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = TOP_LEFT;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = TOP_CENTER;
      boolean var3 = true;
      var10000[2] = TOP_RIGHT;
      var3 = true;
      var10000[3] = BOTTOM_LEFT;
      var3 = true;
      var10000[4] = BOTTOM_RIGHT;
      return var10000;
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
