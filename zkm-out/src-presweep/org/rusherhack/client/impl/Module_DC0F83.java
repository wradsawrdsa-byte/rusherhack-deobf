package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Module_DC0F83 extends ToggleableModule {
   private final BooleanSetting C_01EA;
   private final BooleanSetting helpCommand;
   private final NumberSetting<Float> ListHudElement$ListItem$4;
   private final NumberSetting<Float> Ô;
   private final NumberSetting<Float> Ƽ;
   private final NumberSetting<Float> X;
   private final BooleanSetting RusherhackImpl14;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void ShortListHudElementImpl2(EventUpdate var1) {
      class_746 var4;
      Module_DC0F83 var5;
      Object var7;
      Object var10002;
      var5 = this;
      Ű.Ã();
      var14 = PlayerUtils.getInput();
      class_746 var10001 = Globals.mc.field_1724;
      var7 = class_746.method_5771();
      var4 = var10001;
      var10002 = class_746.method_5799();
      label127:
      if (var4 != null) {
         if (var10002 == 0) {
            var10002 = var5.RusherhackImpl14;
            Boolean var10003 = (Boolean)Setting.getValue();
            Object var10004 = Boolean.booleanValue();
            if (var4 != null) {
               if (var10004 == false) {
                  return;
               }

               var10004 = var7;
            }

            if (var4 == null) {
               break label127;
            }

            if (var10004 == false) {
               return;
            }
         }

         var10002 = Globals.mc.field_1724.field_5976;
      }

      label132: {
         if (var4 != null) {
            if (var10002 != 0) {
               return;
            }

            var10002 = Globals.mc.field_1724;
            if (var4 == null) {
               break label132;
            }

            class_746.method_6128();
         }

         if (var10002 != 0) {
            return;
         }

         Setting.getValue();
      }

      float var6 = Float.floatValue() / 5.0F;
      float var10007;
      if (var7 != false) {
         Float var10006 = (Float)Setting.getValue();
         var10007 = Float.floatValue();
         var6 = var10006 * var10007;
      }

      label134: {
         var12 = var6;
         Object var10005 = PlayerInput.jumping();
         if (var4 != null) {
            if (var10005 != 0) {
               var12 /= 2.0F;
               if (var4 != null) {
                  Boolean var17 = (Boolean)Setting.getValue();
                  var10007 = (float)Boolean.booleanValue();
                  if (var10007 != false) {
                     var10007 = var12;
                     var12 = (Float)Setting.getValue() * Float.floatValue();
                  }
               }
               break label134;
            }

            var10005 = var14;
            PlayerInput.sneaking();
         }

         if (var4 != null) {
            if (var10005 == 0) {
               var12 = -0.003F;
               break label134;
            }

            var12 = -var6 / 2.0F;
            var10005 = var5.helpCommand;
            Boolean var16 = (Boolean)Setting.getValue();
            var10007 = (float)Boolean.booleanValue();
         }

         if (var4 != null) {
            if (var10005 == 0) {
               break label134;
            }

            var10005 = var7;
         }

         if (var10005 != 0) {
            float var13 = (float)class_746.method_18798().field_1351;
         }

         var12 = (Float)Setting.getValue() * Float.floatValue();
         var10007 = var6;
      }

      double var8;
      double var10;
      label81: {
         label80: {
            var15 = PlayerUtils.getDirectionalSpeed(var10007);
            var8 = class_746.method_18798().field_1352;
            var10 = class_746.method_18798().field_1350;
            BooleanSetting var10009 = org.rusherhack.client.GlobalsImpl14.Լ(Globals.mc.field_1724);
            if (var4 != null) {
               if (var10009 != false) {
                  break label80;
               }

               var10009 = var5.C_01EA;
               Boolean var10010 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10009 != false) {
               break label81;
            }
         }

         int var10011 = 3 >> 2;
         boolean var10013 = true;
         var8 = MathUtils.interpolate(var15[var10011], var8, 0.6);
         int var10012 = 2 ^ 3;
         var10 = MathUtils.interpolate(var15[2 ^ 3], var10, 0.6);
      }

      class_746.method_18800(var8, var12, var10);
   }

   public Module_DC0F83() {
      super(EnchantReference.$("f#E'C\u0011A'T&"), ItemUtils.$("q\u001d\u0016\u0014W\u0001B\u0017DR_\u001c\u0016\u0005W\u0006S\u0000"), ModuleCategory.MOVEMENT);
      String var10010 = EnchantReference.$("}#G#");
      int var10013 = 5 >> 2;
      this.RusherhackImpl14 = new BooleanSetting(var10010, Boolean.valueOf((5 >> 2 != 0)));
      String var10009 = ItemUtils.$("r\u0017F\u0006^!B\u0000_\u0016S\u0000d\u0017G\u0007_\u0000S\u0016");
      int var10 = 3 ^ 3;
      boolean var10012 = true;
      this.C_01EA = new BooleanSetting(var10009, Boolean.valueOf((var10 != 0)));
      this.X = new NumberSetting<>(EnchantReference.$("\u0011A'T&"), 1.0F, 0.1F, 10.0F);
      String var10007 = ItemUtils.$("`\u0017D\u0006_\u0011W\u001e");
      int var11 = 2 ^ 3;
      this.helpCommand = new BooleanSetting(var10007, true ^ true);
      this.ListHudElement$ListItem$4 = new NumberSetting<>(EnchantReference.$("\u0017A5P0U1|7]6"), 2.0F, 0.0F, 5.0F);
      this.Ô = new NumberSetting<>(ItemUtils.$("6Y\u0005X\u0005W\u0000R\u0001{\u0007Z\u0006"), 2.0F, 0.0F, 5.0F);
      this.Ƽ = new NumberSetting<>(EnchantReference.$("}#G#|7]6X2]+T0"), 0.4F, 0.0F, 10.0F);
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = true;
      var10003 = 2 & 5;
      int var10005 = 1;
      var10001[var10003] = this.ListHudElement$ListItem$4;
      var10005 = 5 >> 2;
      var10001[5 >> 2] = this.Ô;
      Setting.addSubSettings(var10001);
      int var10004 = 1;
      Setting[] var10002 = new Setting[5];
      var10004 = true;
      var10004 = 5 >> 3;
      int var10006 = 1;
      var10002[var10004] = this.RusherhackImpl14;
      var10006 = 3 >> 1;
      var10002[3 >> 1] = this.C_01EA;
      boolean var7 = true;
      var10002[2] = this.X;
      var7 = true;
      var10002[3] = this.helpCommand;
      var7 = true;
      var10002[4] = this.Ƽ;
      Module.registerSettings(var10002);
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
