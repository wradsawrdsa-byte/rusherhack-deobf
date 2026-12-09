package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class ColorSetting$7 extends ColorSetting {
   @Override
   public boolean isThemeSync() {
      Setting[] var3 = method_0425.Rusherhack$110();
      RusherHackAPI.getHudManager();
      if (IHudManager.isThemeColorSynced()) {
         int var10003 = 4 ^ 5;
         return true ^ true;
      } else {
         return super.isThemeSync();
      }
   }

   public ColorSetting$7(h var1, String var2, Color var3) {
      Color var4 = var3;
      ColorSetting$7 var5 = this;
      this(var2, var4);
   }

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

      IHudManager.getPrimaryColor();
      int var8 = ColorSetting.getAlpha();
      return ColorUtils.transparency((Color)this, var8);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
