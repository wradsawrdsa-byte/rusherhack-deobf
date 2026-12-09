package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class ColorSetting$3 extends ColorSetting {
   @Override
   public Color getValue() {
      Setting[] var3 = method_0425.Rusherhack$110();
      RusherHackAPI.getHudManager();
      if (var3 == null) {
         if (!IHudManager.isGlobalColorSynced()) {
            return super.getValue();
         }

         RusherHackAPI.getHudManager();
      }

      IHudManager.getSecondaryColor();
      int var8 = ColorSetting.getAlpha();
      return ColorUtils.transparency((Color)this, var8);
   }

   public ColorSetting$3(ShortListHudElementImpl3 var1, String var2, Color var3) {
      Color var4 = var3;
      ColorSetting$3 var5 = this;
      this(var2, var4);
   }

   @Override
   public boolean isThemeSync() {
      Setting[] var3 = method_0425.Rusherhack$110();
      RusherHackAPI.getHudManager();
      if (IHudManager.isThemeColorSynced()) {
         int var10003 = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         return super.isThemeSync();
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
