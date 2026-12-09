package org.rusherhack.client.impl;

import java.awt.Color;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.core.setting.Setting;

public final class ColorSetting$9 extends ColorSetting {
   public ColorSetting$9(Ŧ var1, String var2, Color var3) {
      Color var4 = var3;
      ColorSetting$9 var5 = this;
      var5.Module_2C3908 = var1;
      this(var2, var4);
   }

   @Override
   public void setHue(float var1) {
      float var2 = var1;
      Ŧ.primaryColor();
      ColorSetting.setHue(var2);
   }

   @Override
   public void setBlue(int var1) {
      int var2 = var1;
      Ŧ.primaryColor();
      ColorSetting.setBlue(var2);
   }

   @Override
   public boolean isAlphaAllowed() {
      Ŧ.primaryColor();
      return ColorSetting.isAlphaAllowed();
   }

   @Override
   public boolean isRainbow() {
      Ŧ.primaryColor();
      return ColorSetting.isRainbow();
   }

   @Override
   public void setAlpha(int var1) {
      int var2 = var1;
      Ŧ.primaryColor();
      ColorSetting.setAlpha(var2);
   }

   @Override
   public void setRed(int var1) {
      int var2 = var1;
      Ŧ.primaryColor();
      ColorSetting.setRed(var2);
   }

   @Override
   public Color getValue() {
      Ŧ.primaryColor();
      return ColorSetting.getValue();
   }

   @Override
   public void setGreen(int var1) {
      int var2 = var1;
      Ŧ.primaryColor();
      ColorSetting.setGreen(var2);
   }

   @Override
   public ColorSetting setRainbow(boolean var1) {
      boolean var2 = var1;
      Ŧ.primaryColor();
      return ColorSetting.setRainbow(var2);
   }

   @Override
   public boolean isRainbowAllowed() {
      Ŧ.primaryColor();
      return ColorSetting.isRainbowAllowed();
   }

   @Override
   public Color getRealValue() {
      Ŧ.primaryColor();
      return ColorSetting.getValue();
   }

   @Override
   public int getAlpha() {
      Ŧ.primaryColor();
      return ColorSetting.getAlpha();
   }

   public void CommandDispatcherImpl(Color var1) {
      Color var2 = var1;
      Ŧ.primaryColor();
      Setting.setValue(var2);
   }

   @Override
   public void setRainbowOffset(int var1) {
      int var2 = var1;
      Ŧ.primaryColor();
      ColorSetting.setRainbowOffset(var2);
   }

   @Override
   public int getRainbowOffset() {
      Ŧ.primaryColor();
      return ColorSetting.getRainbowOffset();
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      CommandDispatcherImpl((Color)var2);
   }

   @Override
   public ColorSetting$RainbowMode getRainbowMode() {
      Ŧ.primaryColor();
      return ColorSetting.getRainbowMode();
   }

   @Override
   public boolean reset() {
      Ŧ.primaryColor();
      return Setting.reset();
   }

   @Override
   public void setRainbowMode(ColorSetting$RainbowMode var1) {
      ColorSetting$RainbowMode var2 = var1;
      Ŧ.primaryColor();
      ColorSetting.setRainbowMode(var2);
   }
}
