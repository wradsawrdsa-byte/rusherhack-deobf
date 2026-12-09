package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2611;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3908;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Pair;

public final class Module_83DB6A extends ToggleableModule {
   private final ColorSetting C_0298;
   private final BooleanSetting Rusherhack$120;
   private final ColorSetting C_015E;
   private List<class_2586> Ϝ;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void RichTextView$2(org.rusherhack.client.impl.events.game.EventImpl3 var1) {
      Module_83DB6A var17 = this;
      float var13 = org.rusherhack.client.impl.events.game.EventImpl3.Ш();
      class_243 var4 = class_746.method_5836(var13);
      class_243 var14 = class_746.method_5828(var13);
      double var5 = PlayerUtils.getBlockReach();
      class_243 var15 = class_243.method_1031(var14.field_1352 * var5, var14.field_1351 * var5, var14.field_1350 * var5);
      class_3959 var10004 = new class_3959(var4, var15, class_3960.field_17559, class_242.field_1348, Globals.mc.field_1724);
      Predicate var11 = var1x -> {
         Module_83DB6A var5x = this;
         AutoEat.Ō();
         List var10001 = var5x.Ϝ;
         Iterator var6 = List.iterator();
         List var4x = var10001;

         while (Iterator.hasNext()) {
            class_2586 var10003 = (class_2586)Iterator.next();
            class_2586.method_11016();
            int var10005 = class_2338.equals(var1x);

            while (var10005 != 0) {
               var10005 = 2 ^ 3;
               int var10007 = 2 ^ 3;
               if (var4x == false) {
                  return (var10005 != 0);
               }
            }
         }

         boolean var10004x = true;
         return false;
      };
      class_3965 var16 = org.rusherhack.client.GlobalsImpl11.Module_C30314(var10004, var11);
      if (class_3965.method_17783() == class_240.field_1332) {
         class_3965 var12 = var16;
         Globals.mc.field_1765 = var12;
      }
   }

   public Module_83DB6A() {
      super(ItemUtils.$("5^\u001dE\u0006~\u0013X\u0016"), Pair.$("\tE$F?ZhP'\\h]'\t!G<L:H+]h^!] \t*E'J#Zh] ['\\/Ah^)E$Z"), ModuleCategory.PLAYER);
      String var10007 = ItemUtils.$("d\u0017X\u0016S\u0000");
      int var10010 = 2 ^ 3;
      this.Rusherhack$120 = new BooleanSetting(var10007, true ^ true);
      String var10006 = Pair.$("j'E'[");
      float var7 = 0.2F;
      this.C_0298 = new ColorSetting(var10006, ColorUtils.transparency(Color.RED, var7));
      String var10005 = ItemUtils.$("!S\u001eS\u0011B\u0017R1Y\u001eY\u0000");
      float var8 = 0.2F;
      this.C_015E = new ColorSetting(var10005, ColorUtils.transparency(Color.GREEN, var8));
      ArrayList var9 = new ArrayList();
      this.Ϝ = var9;
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = true;
      var10003 = 3 ^ 3;
      boolean var14 = true;
      var10001[var10003] = this.C_0298;
      int var15 = 4 ^ 5;
      var10001[4 ^ 5] = this.C_015E;
      Setting.addSubSettings(var10001);
      int var10004 = 5 >> 2;
      Setting[] var10002 = new Setting[5 >> 2];
      int var12 = 1;
      var12 = 3 & 4;
      boolean var16 = true;
      var10002[var12] = this.Rusherhack$120;
      Module.registerSettings(var10002);
   }

   @Subscribe
   private void C_01EA(EventRender3D var1) {
      int var4 = AutoEat.Ō();
      Module_83DB6A var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         IRenderer3D var7 = EventRender3D.getRenderer();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         Iterator var25 = List.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               IRenderer3D.end();
               break;
            }

            class_2586 var6 = (class_2586)Iterator.next();
            class_2338 var24 = class_2586.method_11016();
            if (var4 != 0) {
               break;
            }

            class_3965 var10009;
            label50: {
               class_239 var9 = Globals.mc.field_1765;
               var10009 = Globals.mc.field_1765 instanceof class_3965;
               label49:
               if (var4 == 0) {
                  if (var10009 != false) {
                     var10009 = (class_3965)var9;
                     class_3965.method_17777();
                     boolean var10011 = class_2338.equals(var24);
                     if (var4 != 0) {
                        break label49;
                     }

                     if (var10011) {
                        int var10013 = 3 >> 1;
                        break label50;
                     }
                  }

                  var10009 = false;
               }

               boolean var26 = true;
            }

            class_3965 var8 = var10009;
            class_2586.method_11010();
            class_2338 var14 = var24;
            class_2680.method_26218(Globals.mc.field_1687, var14);
            double var10014 = class_2338.method_10263();
            double var10016 = class_2338.method_10264();
            double var10018 = class_2338.method_10260();
            int var10020 = 1;
            var10020 = 5 >> 2;
            int var10019 = 5 >> 2;
            Object var10021 = var8;
            if (var4 == 0) {
               if (var8 != false) {
                  var10021 = var5.C_015E;
                  ColorSetting.getValueRGB();
               } else {
                  var10021 = var5.C_0298;
                  ColorSetting.getValueRGB();
               }
            }

            Object var15 = var10021;
            int var16 = var10020;
            int var17 = var10019;
            double var19 = var10018;
            class_2338 var21 = var24;
            double var23 = var10016;
            IRenderer3D.drawShape((class_265)var24, var23, (double)var21, var19, (var17 != 0), (var16 != 0), (int)var15);
         }
      }
   }

   @Subscribe
   private void Ȗ(EventUpdate var1) {
      Module_83DB6A var9 = this;
      List var8 = ListView$3();
      var9.Ϝ = var8;
   }

   private List<class_2586> ListView$3() {
      int var10000 = AutoEat.Ō();
      ArrayList var4 = new ArrayList();
      int var3 = var10000;
      int var10002 = 3 >> 1;
      WorldUtils.getBlockEntities((3 >> 1 != 0));
      Iterator var5 = List.iterator();

      while (Iterator.hasNext()) {
         class_2586 var15;
         class_2586 var10003 = var15 = (class_2586)Iterator.next();
         if (var3 == 0) {
            if (var10003 == null) {
               continue;
            }

            var10003 = var15;
         }

         class_2338 var10004;
         label62: {
            var10003 = var10003 instanceof class_3908;
            label54:
            if (var3 == 0) {
               if (var10003 == 0) {
                  var10003 = var15 instanceof class_2611;
                  if (var3 != 0) {
                     break label54;
                  }

                  if (var10003 == false) {
                     continue;
                  }
               }

               var10003 = var15;
               var10004 = class_2586.method_11016();
               if (var3 != 0) {
                  break label62;
               }

               double var18;
               int var17 = (var18 = B.Render$24(var10004) - 1.74 - PlayerUtils.getBlockReach()) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
            }

            if (var10003 > 0) {
               return var4;
            }

            var10004 = class_2586.method_11016();
            boolean var10006 = true;
         }

         int var10005 = 2 & 5;
         int var10007 = 4 ^ 5;
         double var11 = PlayerUtils.getBlockReach();
         int var13 = var10005;
         int var14 = var10007;
         if (org.rusherhack.client.GlobalsImpl7.ArgImpl11(var10004, (var14 != 0), (var13 != 0), var11) != null) {
            List.add(var15);
         }
      }

      return var4;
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
