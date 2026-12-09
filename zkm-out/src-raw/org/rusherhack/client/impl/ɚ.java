package org.rusherhack.client.impl;

import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.core.setting.EnumSetting;

public final class ɚ extends EnumSetting {
   public void О(ColorSetting$RainbowMode var1) {
      ColorSetting$RainbowMode var2 = var1;
      ɚ var3 = this;
      var3.setValue(var2);
      ColorSetting.setRainbowMode(var2);
   }

   public ɚ(Q var1, String var2, ColorSetting$RainbowMode var3, ColorSetting var4) {
      ColorSetting var5 = var4;
      ɚ var6 = this;
      var6.ϒ = var5;
      var6./* $VF: Unable to resugar constructor */<init>(var2, var3);
   }

   @Override
   public Object getValue() {
      return ŭ();
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      О((ColorSetting$RainbowMode)var2);
   }

   public ColorSetting$RainbowMode ŭ() {
      return ColorSetting.getRainbowMode();
   }
}
