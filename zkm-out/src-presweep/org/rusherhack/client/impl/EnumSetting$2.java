package org.rusherhack.client.impl;

import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.core.setting.EnumSetting;

public final class EnumSetting$2 extends EnumSetting {
   public void О(ColorSetting$RainbowMode var1) {
      ColorSetting$RainbowMode var2 = var1;
      EnumSetting$2 var3 = this;
      var3.setValue(var2);
      ColorSetting.setRainbowMode(var2);
   }

   public EnumSetting$2(Q var1, String var2, ColorSetting$RainbowMode var3, ColorSetting var4) {
      ColorSetting var5 = var4;
      EnumSetting$2 var6 = this;
      var6.ShortListHudElementImpl7 = var5;
      this(var2, var3);
   }

   @Override
   public Object getValue() {
      return CommandDispatcherImpl();
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      О((ColorSetting$RainbowMode)var2);
   }

   public ColorSetting$RainbowMode CommandDispatcherImpl() {
      return ColorSetting.getRainbowMode();
   }
}
