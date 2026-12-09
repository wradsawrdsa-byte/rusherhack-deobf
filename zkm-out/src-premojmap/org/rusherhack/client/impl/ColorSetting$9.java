package org.rusherhack.client.impl;

import java.awt.Color;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.core.setting.Setting;

public final class ColorSetting$9 extends ColorSetting {
   public ColorSetting$9(member_0166 var1, String var2, Color var3) {
      Color var4 = var3;
      ColorSetting$9 var5 = this;
      var5.Module_2C3908 = var1;
      this(var2, var4);
   }

   @Override
   public void setHue(float var1) {
      float var2 = var1;
      member_0166.primaryColor();
      ColorSetting.setHue(var2);
   }

   @Override
   public void setBlue(int var1) {
      int var2 = var1;
      member_0166.primaryColor();
      ColorSetting.setBlue(var2);
   }

   @Override
   public boolean isAlphaAllowed() {
      member_0166.primaryColor();
      return ColorSetting.isAlphaAllowed();
   }

   @Override
   public boolean isRainbow() {
      member_0166.primaryColor();
      return ColorSetting.isRainbow();
   }

   @Override
   public void setAlpha(int var1) {
      int var2 = var1;
      member_0166.primaryColor();
      ColorSetting.setAlpha(var2);
   }

   @Override
   public void setRed(int var1) {
      int var2 = var1;
      member_0166.primaryColor();
      ColorSetting.setRed(var2);
   }

   @Override
   public Color getValue() {
      member_0166.primaryColor();
      return ColorSetting.getValue();
   }

   @Override
   public void setGreen(int var1) {
      int var2 = var1;
      member_0166.primaryColor();
      ColorSetting.setGreen(var2);
   }

   @Override
   public ColorSetting setRainbow(boolean var1) {
      boolean var2 = var1;
      member_0166.primaryColor();
      return ColorSetting.setRainbow(var2);
   }

   @Override
   public boolean isRainbowAllowed() {
      member_0166.primaryColor();
      return ColorSetting.isRainbowAllowed();
   }

   @Override
   public Color getRealValue() {
      member_0166.primaryColor();
      return ColorSetting.getValue();
   }

   @Override
   public int getAlpha() {
      member_0166.primaryColor();
      return ColorSetting.getAlpha();
   }

   public void CommandDispatcherImpl(Color var1) {
      Color var2 = var1;
      member_0166.primaryColor();
      Setting.setValue(var2);
   }

   @Override
   public void setRainbowOffset(int var1) {
      int var2 = var1;
      member_0166.primaryColor();
      ColorSetting.setRainbowOffset(var2);
   }

   @Override
   public int getRainbowOffset() {
      member_0166.primaryColor();
      return ColorSetting.getRainbowOffset();
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      CommandDispatcherImpl((Color)var2);
   }

   @Override
   public ColorSetting$RainbowMode getRainbowMode() {
      member_0166.primaryColor();
      return ColorSetting.getRainbowMode();
   }

   @Override
   public boolean reset() {
      member_0166.primaryColor();
      return Setting.reset();
   }

   @Override
   public void setRainbowMode(ColorSetting$RainbowMode var1) {
      ColorSetting$RainbowMode var2 = var1;
      member_0166.primaryColor();
      ColorSetting.setRainbowMode(var2);
   }
}
