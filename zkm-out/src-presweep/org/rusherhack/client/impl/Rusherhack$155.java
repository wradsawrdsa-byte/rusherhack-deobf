package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import net.minecraft.class_2561;
import net.minecraft.class_357;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Rusherhack$155 extends class_357 {
   @Override
   public void method_25346() {
      method_25355(class_2561.method_43470("Delay: " + DecimalFormat.format(Setting.getValue()) + "s"));
   }

   public Rusherhack$155(Module_7A6F06 var1, int var2, int var3, int var4, int var5, class_2561 var6, double var7) {
      class_2561 var9 = var6;
      Rusherhack$155 var10 = this;
      var10.ý = var1;
      this(var2, var3, var4, var5, var9, var7);
   }

   @Override
   public void method_25344() {
      Module_7A6F06 var10001 = this.ý;
      long var9 = System.currentTimeMillis();
      var10001.Module_2A3B58 = var9;
      Double var11 = (Double)NumberSetting.getMaximum();
      double var3 = Double.doubleValue();
      double var10003 = this.field_22753 * var3;
      Double var10005 = (Double)NumberSetting.getMinimum();
      Double.doubleValue();
      NumberSetting.setValue(MathUtils.clamp((double)this.ý.Ē, (Double)NumberSetting.getMaximum(), Double.doubleValue()));
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
