package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.core.utils.ColorUtils;

public final class ʱ extends ColorSetting {
   @Override
   public boolean isThemeSync() {
      String[] var3 = Ӟ.Ϸ();
      RusherHackAPI.getHudManager();
      if (IHudManager.isThemeColorSynced()) {
         int var10003 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         return super.isThemeSync();
      }
   }

   public ʱ(Ӟ var1, String var2, Color var3) {
      Color var4 = var3;
      ʱ var5 = this;
      this(var2, var4);
   }

   @Override
   public Color getValue() {
      String[] var3 = Ӟ.Ϸ();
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

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
