package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10799;
import net.minecraft.class_1291;
import net.minecraft.class_1292;
import net.minecraft.class_1293;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_5244;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_8921;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ListHudElement$ListItem$3 extends ListHudElement$ListItem {
   public class_1293 C_01EA;
   public final class_6880<class_1291> ɢ;
   private static final Map e = new HashMap(13);

   public ListHudElement$ListItem$3(ListHudElementImpl2 var1, ListHudElement var2, class_1293 var3) {
      class_1293 var11 = var3;
      ListHudElement$ListItem$3 var12 = this;
      var12.ˢ = var1;
      this(var1, var2);
      var11.ɢ = class_1293.method_5579();
      ListHudElement$ListItem$3 var10 = var12;
      ((ListHudElement$ListItem$3)var11).C_01EA = var10;
   }

   @Override
   public boolean shouldRemove() {
      Setting[] var3 = Х.Rusherhack$110();
      label25:
      if (var3 != null || Globals.mc.field_1724 != null) {
         boolean var10001 = class_746.method_6059(this.ɢ);
         if (var3 == null) {
            if (!var10001) {
               break label25;
            }

            var10001 = false;
            boolean var10003 = true;
         }

         return var10001;
      }

      boolean var4 = true;
      return true;
   }

   @Override
   public void render(RenderContext var1, int var2) {
      Setting[] var5;
      ListHudElement$ListItem$3 var6;
      class_1293 var10004;
      label91: {
         var5 = Х.Rusherhack$110();
         var6 = this;
         ListHudElement$ListItem.getParent();
         var23 = HudElement.getAlignment();
         Boolean var10003 = (Boolean)Setting.getValue();
         var10004 = Boolean.booleanValue();
         label90:
         if (var5 == null) {
            if (var10004 != false) {
               var10004 = var6.C_01EA;
               boolean var10005 = class_1293.method_5592();
               if (var5 != null) {
                  break label90;
               }

               if (var10005) {
                  int var10007 = 2 ^ 3;
                  break label91;
               }
            }

            var10004 = false;
         }

         boolean var10006 = true;
      }

      class_1293 var7;
      HudElement$Alignment var28;
      label81: {
         label98: {
            var7 = var10004;
            label78:
            if (var5 == null) {
               if (var7 != false) {
                  var28 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
                  if (var5 != null) {
                     break label81;
                  }

                  if (var28 != false) {
                     break label98;
                  }

                  var28 = var23;
                  boolean var29 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
                  if (var5 != null) {
                     break label81;
                  }

                  if (var29) {
                     break label98;
                  }

                  boolean var31 = HudElement$Alignment.equals(HudElement$Alignment.TOP_CENTER);
                  if (var5 != null) {
                     break label78;
                  }

                  if (var31) {
                     break label98;
                  }
               }

               boolean var27 = false;
            }

            var28 = true;
            boolean var30 = true;
            break label81;
         }

         var28 = true;
         boolean var32 = true;
      }

      HudElement$Alignment var8 = var28;
      ListHudElement$ListItem.getFontRenderer();
      getText();
      Object var10009 = var8 != false ? 10.0 : 0.0;
      int var13 = ListHudElement$ListItem.getColor(var2);
      ListHudElement$ListItem$3 var15 = var6;
      double var17 = 0.0;
      IFontRenderer.drawString((class_5348)var10009, var17, (double)var15, var13);
      if (var7 != false) {
         class_332 var25 = RenderContext.graphics();
         Matrix3x2fStack var26 = RenderContext.pose();
         class_2960 var24 = class_329.method_71644(class_1293.method_5579());
         Matrix3x2fStack.pushMatrix();
         ListHudElement$ListItem$3 var10014;
         if (var26 != false) {
            var10014 = 0.0F;
         } else {
            var10014 = var6;
            float var10015 = (float)(getWidth() - 10.0);
         }

         Matrix3x2fStack.translate((float)var10014, 0.0F);
         Matrix3x2fStack.scale(0.5F, 0.5F);
         int var10021 = 3 >> 2;
         boolean var10023 = true;
         int var10022 = 2 & 5;
         boolean var10024 = true;
         boolean var10025 = true;
         boolean var10026 = true;
         int var18 = 18;
         int var19 = 18;
         int var20 = var10022;
         int var21 = var10021;
         class_2960 var22 = var24;
         class_332.method_52706(class_10799.field_56883, var22, var21, var20, var19, var18);
         Matrix3x2fStack.popMatrix();
      }
   }

   @Override
   public double getWidth() {
      Boolean var10005;
      class_1293 var10006;
      Setting[] var3 = Х.Rusherhack$110();
      ListHudElement$ListItem.getFontRenderer();
      IFontRenderer.getStringWidth(ListHudElement$ListItem.toString());
      var10005 = (Boolean)Setting.getValue();
      var10006 = Boolean.booleanValue();
      label26:
      if (var3 == null) {
         if (var10006 != 0) {
            var10006 = this.C_01EA;
            int var10007 = class_1293.method_5592();
            if (var3 != null) {
               break label26;
            }

            if (var10007) {
               var10007 = 10;
               boolean var10009 = true;
               return var10005 + (double)var10006;
            }
         }

         var10006 = false;
      }

      boolean var10008 = true;
      return var10005 + (double)var10006;
   }

   @Override
   public class_2561 getText() {
      class_5250 var4;
      label42: {
         ListHudElement$ListItem$3 var5 = this;
         Х.Rusherhack$110();
         class_5250 var10001 = class_2561.method_43473();
         var4 = class_5250.method_10852(ListHudElementImpl2.Ŀ(var5.C_01EA));
         class_5250 var3 = var10001;
         ListHudElementImpl2.Ǉ(var5.ˢ);
         ListHudElement$ColorMode var10002 = (ListHudElement$ColorMode)Setting.getValue();
         BooleanSetting var10003 = ListHudElement$ColorMode.equals(ListHudElement$ColorMode.DYNAMIC);
         if (var3 == null) {
            if (var10003 != false) {
               class_1293.method_5579();
               class_1291 var10007 = (class_1291)class_6880.comp_349();
               class_5250.method_27696(class_2583.method_36139(class_1291.method_5556()));
            }

            if (var3 != null) {
               break label42;
            }

            var10003 = var5.ˢ.AutoEat;
            Boolean var10004 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10003 == false) {
            return var4;
         }
      }

      float var14 = 1.0F;
      class_638 var10005 = Globals.mc.field_1687;
      class_8921 var10006 = class_638.method_54719();
      float var10 = class_8921.method_54748();
      class_8921 var11 = var10006;
      class_2561 var12 = class_1292.method_5577((class_1293)var10005, (float)var11, var10);
      class_2561.method_43473();
      Boolean var15 = (Boolean)Setting.getValue();
      class_5250.method_27693(Boolean.booleanValue() ? RusherhackImpl31.p("j") : "");
      class_5250.method_10852(var12);
      Boolean var10011 = (Boolean)Setting.getValue();
      class_5250.method_27693(Boolean.booleanValue() ? Animation.$("4") : "");
      class_5250 var13 = class_5250.method_27696(class_2583.method_36139(ColorSetting.getValueRGB()));
      class_5250.method_10852(class_5244.field_41874);
      class_5250.method_10852(var13);
      return var4;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
