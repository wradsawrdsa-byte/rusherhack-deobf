package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.core.utils.ColorUtils;

public final class TextHudElement$2 extends ColorSetting {
   public TextHudElement$2(TextHudElement var1, String var2, Color var3) {
      Color var4 = var3;
      TextHudElement$2 var5 = this;
      this(var2, var4);
   }

   @Override
   public Color getValue() {
      int[] var3 = HudElement.Rusherhack$67();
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

   @Override
   public boolean isThemeSync() {
      int[] var3 = HudElement.Rusherhack$67();
      RusherHackAPI.getHudManager();
      if (IHudManager.isThemeColorSynced()) {
         int var10003 = 4 ^ 5;
         return true ^ true;
      } else {
         return super.isThemeSync();
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
