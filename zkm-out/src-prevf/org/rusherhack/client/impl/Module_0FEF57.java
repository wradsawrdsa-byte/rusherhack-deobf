package org.rusherhack.client.impl;

import java.awt.Color;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_0FEF57 extends ToggleableModule {
   public static final ColorSetting r = ColorSetting.setThemeSync(true ^ true);
   public static Module_0FEF57 DataOutputImpl;
   public static final BooleanSetting ResizeableWindowImpl8;

   public Module_0FEF57() {
      super(
         ContextAction.$("{\u0010@\u001fK\u001e^4G\u0012A\u0010G\u0005"),
         Version.$(
            " \u0019\u0006\u001d\u001eX\u0019\u0010\bX\b\u0016\u000e\u0010\f\u0016\u0019X\n\u0014\u0004\u0016\u0019X\u001f\u0019\u0004\u0016\u000f\u0017\u001a"
         ),
         ModuleCategory.RENDER
      );
      DataOutputImpl = this;
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var10001[var10003] = r;
      var10005 = 5 >> 2;
      var10001[5 >> 2] = ResizeableWindowImpl8;
      Module.registerSettings(var10001);
   }

   static {
      new ColorSetting(ContextAction.$("2F\u001dF\u0003"), Color.RED);
      int var10003 = 3 >> 1;
      ColorSetting.setRainbow((3 >> 1 != 0));
      int var10004 = 2 ^ 3;
      String var0 = Version.$("+\u0019\n\u0002\u0016\n");
      int var10007 = 5 >> 2;
      ResizeableWindowImpl8 = new BooleanSetting(var0, Boolean.valueOf((5 >> 2 != 0)));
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
