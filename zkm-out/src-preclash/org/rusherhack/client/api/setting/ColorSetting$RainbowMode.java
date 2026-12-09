package org.rusherhack.client.api.setting;

import org.rusherhack.core.command.exceptions.DispatchException;

public enum ColorSetting$RainbowMode {
   RAINBOW,
   DEFAULT,
   GRADIENT;

   ColorSetting$RainbowMode() {
      int var3 = var2;
      ColorSetting$RainbowMode var4 = this;
      this(var1, var3);
   }

   private static ColorSetting$RainbowMode[] Module_0FEF57() {
      int var10002 = 1;
      ColorSetting$RainbowMode[] var10000 = new ColorSetting$RainbowMode[3];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = DEFAULT;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = RAINBOW;
      boolean var3 = true;
      var10000[2] = GRADIENT;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = DispatchException.$(".\u0003,\u0007?\n>");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      DEFAULT = new ColorSetting$RainbowMode();
      var10002 = DispatchException.$("8\u0007#\b(\t=");
      var10005 = 3 & 5;
      RAINBOW = new ColorSetting$RainbowMode();
      var10002 = DispatchException.$("\u00018\u0007.\u000f/\b>");
      boolean var3 = true;
      GRADIENT = new ColorSetting$RainbowMode();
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
