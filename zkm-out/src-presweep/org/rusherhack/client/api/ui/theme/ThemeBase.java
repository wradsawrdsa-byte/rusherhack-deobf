package org.rusherhack.client.api.ui.theme;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;

public abstract class ThemeBase implements ITheme {
   private final ColorSetting Rusherhack$88;
   private final List<Setting<?>> Ք;
   private final String ʕ;
   private final String ArgImpl13;
   private static Setting[] ʯ;

   public ThemeBase(String var1, String var2, Color var3) {
      Color var7 = var3;
      ThemeBase var8 = this;
      ArgImpl5();
      int var10001 = 3 & 5;
      super();
      var8.Ք = new ArrayList<>();
      String var10011 = Notification.$("`7O7Q");
      int var10014 = 5 >> 3;
      boolean var10016 = true;
      boolean var10017 = true;
      boolean var10018 = true;
      boolean var10019 = true;
      ColorSetting var10009 = new ColorSetting(var10011, new Color(var10014, 100, 255, 200));
      int var10010 = 5 >> 3;
      boolean var10012 = true;
      ColorSetting var13 = ColorSetting.setThemeSync((var10010 != 0));
      int var14 = 3 & 4;
      boolean var10013 = true;
      var13.Rusherhack$88 = ColorSetting.setThemeSyncAllowed((var14 != 0));
      var8.ArgImpl13 = var10009;
      var8.ʕ = var1;
      ColorSetting var10005 = ((ThemeBase)var2).Rusherhack$88;
      Setting.setValue(var7);
      int var10007 = 1;
      Setting[] var9 = new Setting[var10005];
      var10007 = true;
      var10007 = 3 & 4;
      boolean var12 = true;
      var9[var10007] = var8.Rusherhack$88;
      IFeatureConfigurable.registerSettings(var9);
      ThemeBase var6 = var8;
      if (var6 == null) {
         Setting.Ǭ(false);
      }
   }

   @Override
   public Color getPrimaryColor() {
      return ColorSetting.getValue();
   }

   @Override
   public List<Setting<?>> getSettings() {
      return this.Ք;
   }

   @Override
   public String getDescription() {
      return this.ʕ;
   }

   @Override
   public String getName() {
      return this.ArgImpl13;
   }

   @Override
   public ColorSetting getColorSetting() {
      return this.Rusherhack$88;
   }

   public static void Module_249EE9(Setting[] var0) {
      ʯ = var0;
   }

   public static Setting[] ArgImpl5() {
      return ʯ;
   }

   static {
      if (ArgImpl5() == null) {
         Module_249EE9(new Setting[2]);
      }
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
