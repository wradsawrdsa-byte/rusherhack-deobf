package org.rusherhack.client.impl;

import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Rusherhack$119 extends Rusherhack$147 {
   public Rusherhack$119(Module_1A2A56 var1) {
      Module_1A2A56 var3 = var1;
      Rusherhack$119 var4 = this;
      var4.Rusherhack$131 = var3;
      Module_1A2A56 var2 = var3;
      this(var3, var1x -> lambda$new$0(var2, (class_1799)var1x));
   }

   @Override
   public int C_00AA() {
      int var3 = RusherhackImpl33.Ӆ();
      Rusherhack$119 var4 = this;
      RusherhackImpl33.Υ();
      class_2248 var6 = class_2248.method_9503(class_1799.method_7909());
      Boolean var10003 = (Boolean)Setting.getValue();
      ColorSetting var10004 = Boolean.booleanValue();
      if (var3 != 0) {
         if (var10004 != 0) {
            int var8 = var6 instanceof class_2480;
            if (var3 == 0) {
               return var8;
            }

            if (var8 != 0) {
               int var5 = class_2480.method_26403().field_16011;
               boolean var10005 = var6.equals(class_2246.field_10603);
               if (var3 != 0) {
                  if (var10005) {
                     var5 = class_2248.method_26403().field_16011;
                     return ColorUtils.transparency((int)var4.Rusherhack$131.Պ, ColorSetting.getAlpha());
                  }

                  var10005 = var6.equals(class_2246.field_10268);
               }

               if (var3 != 0 && var10005) {
                  ;
               }

               return ColorUtils.transparency((int)var4.Rusherhack$131.Պ, ColorSetting.getAlpha());
            }
         }

         var10004 = var4.Rusherhack$131.Պ;
         ColorSetting.getValueRGB();
      }

      return (int)var10004;
   }

   @Override
   public List<class_1799> ի() {
      return ItemUtils.getContainerItemsFromStack(RusherhackImpl33.Υ());
   }

   @Override
   public float RusherhackImpl14() {
      Float var10001 = (Float)Setting.getValue();
      return Float.floatValue();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
