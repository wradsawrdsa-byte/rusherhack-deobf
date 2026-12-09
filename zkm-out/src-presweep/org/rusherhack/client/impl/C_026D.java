package org.rusherhack.client.impl;

import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;

public final class C_026D extends Z {
   private final ColorSetting Ы;

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = ClickableImpl.З();
      int var9 = var5;
      C_026D var10 = this;
      if (PanelItemBaseImpl.CommandImpl14(var1, var3) && var9 == 0) {
         int var10003;
         if (!ColorSetting.isThemeSync()) {
            var10003 = 5 >> 2;
            int var10005 = 5 >> 2;
         } else {
            var10003 = 0;
            boolean var11 = true;
         }

         ColorSetting.setThemeSync((var10003 != 0));
         int var12 = 2 ^ 3;
         return true ^ true;
      } else {
         return var10.mouseClicked(var1, var3, var9);
      }
   }

   public C_026D(PanelBase<?> var1, PanelItemBaseImpl var2, ColorSetting var3) {
      ColorSetting var4 = var3;
      C_026D var5 = this;
      this(var1, var2);
      var5.Ы = var4;
   }

   @Override
   public boolean BooleanSetting$2() {
      return ColorSetting.isThemeSync();
   }

   @Override
   public String Қ() {
      return org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("L\u001d}\u0018}&a\u001b{");
   }

   private static String b(byte[] var0) {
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
