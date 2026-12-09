package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Ý extends ToggleableModule {
   private final ȇ Ԏ;
   private final BooleanSetting Ƽ;
   private final EnumSetting<ҳ> ĭ = new EnumSetting<>(PlayerInput.$("8R\u0011X"), ҳ.FILL);
   private final ColorSetting î;
   private final NullSetting ί;
   public static Ý Ρ;
   private final NumberSetting<Integer> ƚ;
   private final EnumSetting<ʡ> ă;
   private static final Map e = new HashMap(13);

   private boolean Ђ(class_1297 var1) {
      String var4 = Ͱ.Շ();
      class_1297 var5 = var1;
      Ý var6 = this;
      if (var5 != null) {
         ȇ var7 = var6.Ԏ;
         boolean var10001 = ȇ.f(var5);
         if (var4 == null) {
            return (boolean)var7;
         }

         if (var10001) {
            int var10003 = 5 >> 2;
            return (5 >> 2 != 0);
         }
      }

      boolean var10002 = true;
      return false;
   }

   @Subscribe(stage = Stage.ON)
   private void ʟ(EventRenderEntity var1) {
      Ͱ.Շ();
      class_1297 var11 = EventRenderEntity.getEntity();
      EventRenderEntity var4 = var1;
      if (var4 == null || Ђ(var11)) {
         class_11659 var10 = EventRenderEntity.getNodeCollector();
         EventRenderEntity.setNodeCollector(ɞ((class_1297)var1, var10));
      }
   }

   public Ý() {
      super(PlayerInput.$("~\u001d\\\u0018N"), CommandException.$("yz[|]w\u001afRw\u001ae[k\u001a\u007fUv_~I2[`_2HwTv_`_v"), ModuleCategory.RENDER);
      String var10003 = CommandException.$("UV{Tf");
      int var10006 = 3 & 5;
      (new BooleanSetting(var10003, true & true)).Ƽ = BooleanSetting.setVisibility(() -> {
         ҳ var10001 = (ҳ)Setting.getValue();
         return ҳ.equals(ҳ.NORMAL);
      });
      (new NullSetting(PlayerInput.$("{\u001cQ\u0019\u001d&X\u0001I\u001cS\u0012N"))).ί = NullSetting.setVisibility(() -> {
         ҳ var10001 = (ҳ)Setting.getValue();
         return ҳ.equals(ҳ.FILL);
      });
      this.ă = new EnumSetting<>(CommandException.$("QU~U`w}^w"), ʡ.STATIC);
      new ColorSetting(PlayerInput.$("~\u001aQ\u001aO"), Color.CYAN);
      ColorSetting.setVisibility(() -> {
         ʡ var10001 = (ʡ)Setting.getValue();
         return ʡ.equals(ʡ.CUSTOM);
      });
      int var10005 = 3 & 4;
      boolean var10007 = true;
      ColorSetting var1 = ColorSetting.setAlphaAllowed((var10005 != 0));
      int var10008 = 3 >> 1;
      var1.î = ColorSetting.setThemeSync((3 >> 1 != 0));
      String var10010 = CommandException.$("SVbRs");
      int var10013 = 1;
      Integer var10011 = 50;
      int var10012 = 3 & 4;
      int var10014 = 1;
      Integer var10 = var10012;
      boolean var10015 = true;
      this.ƚ = new NumberSetting<>(var10010, var10011, var10, 255);
      new ʏ(this, PlayerInput.$("0S\u0001T\u0001T\u0010N"), CommandException.$("y}TtSuO`_2Nz_2_|N{Nk\u001afCb_a"));
      int var10009 = 3 >> 2;
      boolean var6 = true;
      int var11 = 4 ^ 5;
      ȇ var2 = ȇ.Є((var10009 != 0), true ^ true);
      ȇ var4 = ȇ.ő();
      var10013 = 3 >> 1;
      var4.Ԏ = ȇ.ӿ((3 >> 1 != 0));
      Ρ = var2;
      boolean var7 = true;
      Setting[] var3 = new Setting[3];
      boolean var8 = true;
      int var9 = 3 & 4;
      int var16 = 1;
      var3[var9] = this.ă;
      var16 = 5 >> 2;
      var3[5 >> 2] = this.î;
      boolean var18 = true;
      var3[2] = this.ƚ;
      Setting.addSubSettings(var3);
      int var12 = 1;
      Setting[] var5 = new Setting[4];
      var12 = true;
      var12 = 5 >> 3;
      var10014 = true;
      var5[var12] = this.ĭ;
      var10014 = 3 & 5;
      var5[3 & 5] = this.Ƽ;
      boolean var21 = true;
      var5[2] = this.ί;
      var21 = true;
      var5[3] = this.Ԏ;
      Module.registerSettings(var5);
   }

   private class_11659 ɞ(class_1297 var1, class_11659 var2) {
      Ý var6;
      Color var14;
      label29: {
         label31: {
            String var5 = Ͱ.Շ();
            var6 = this;
            ҳ var10001 = (ҳ)Setting.getValue();
            EnumSetting var10002 = ҳ.equals(ҳ.NORMAL);
            if (var5 != null) {
               if (var10002 != false) {
                  new org.rusherhack.client.impl.render.Ǻ();
                  int var10005 = 3 ^ 3;
                  boolean var10007 = true;
                  boolean var16 = true;
                  this(-1, (boolean)var6.Ƽ, (int)((Boolean)Setting.getValue()), Boolean.booleanValue());
                  return var2;
               }

               if (var5 == null) {
                  break label31;
               }

               var10002 = var6.ă;
               ʡ var10003 = (ʡ)Setting.getValue();
               ʡ.equals(ʡ.STATIC);
            }

            if (var10002 != false) {
               RusherHackAPI.colors();
               Colors$ColorMode var11 = Colors$ColorMode.STATIC;
               var14 = Colors.getEntityColor(var1, var11);
               break label29;
            }
         }

         var14 = ColorSetting.getValue();
      }

      Color var13 = var14;
      new org.rusherhack.client.impl.render.Ǻ();
      Object var10006 = 2 ^ 3;
      int var10008 = 2 ^ 3;
      NumberSetting var15 = var6.ƚ;
      Integer var10009 = (Integer)Setting.getValue();
      int var12 = Integer.intValue();
      Color var17 = ColorUtils.transparency((Color)var10009, var12);
      int var10010 = Color.getRGB();
      int var10011 = 3 >> 2;
      boolean var10013 = true;
      this(var15, (boolean)var17, var10010, (var10011 != 0));
      return (class_11659)var10006;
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
