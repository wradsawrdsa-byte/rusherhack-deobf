package org.rusherhack.client.impl;

import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.NumberSetting;

public final class NumberSetting$2 extends NumberSetting {
   public void Rusherhack$53(Integer var1) {
      Integer var2 = var1;
      NumberSetting$2 var3 = this;
      var3.setValue(var2);
      ColorSetting.setRainbowOffset(Integer.intValue());
   }

   @Override
   public Object getValue() {
      return JsonConfigurationImpl();
   }

   public NumberSetting$2(Q var1, String var2, Integer var3, Integer var4, Integer var5, ColorSetting var6) {
      ColorSetting var7 = var6;
      NumberSetting$2 var8 = this;
      var8.Ŧ = var7;
      this(var2, var3, var4, var5);
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      Rusherhack$53((Integer)var2);
   }

   public Integer JsonConfigurationImpl() {
      return ColorSetting.getRainbowOffset();
   }
}
