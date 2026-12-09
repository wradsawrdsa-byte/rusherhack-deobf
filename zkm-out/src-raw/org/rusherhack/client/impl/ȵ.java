package org.rusherhack.client.impl;

import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.NumberSetting;

public final class ȵ extends NumberSetting {
   public void Ŏ(Integer var1) {
      Integer var2 = var1;
      ȵ var3 = this;
      var3.setValue(var2);
      ColorSetting.setRainbowOffset(Integer.intValue());
   }

   @Override
   public Object getValue() {
      return ʀ();
   }

   public ȵ(Q var1, String var2, Integer var3, Integer var4, Integer var5, ColorSetting var6) {
      ColorSetting var7 = var6;
      ȵ var8 = this;
      var8.Ŧ = var7;
      var8./* $VF: Unable to resugar constructor */<init>(var2, var3, var4, var5);
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      Ŏ((Integer)var2);
   }

   public Integer ʀ() {
      return ColorSetting.getRainbowOffset();
   }
}
