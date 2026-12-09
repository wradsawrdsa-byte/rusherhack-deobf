package org.rusherhack.client.api.feature.hud;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public abstract class ResizeableHudElement extends HudElement {
   private double љ;
   private boolean RusherhackImpl32;
   private double Module_EA4702;
   public final NumberSetting<Double> scale;
   private double Module_F4C8D7;
   private static final Map m = new HashMap(13);

   public ResizeableHudElement(String var1) {
      String var15 = var1;
      ResizeableHudElement var16 = this;
      int var17 = 5 >> 2;
      int var10010 = 5 >> 3;
      this(var15);
      boolean var10012 = true;
      int var8 = var10010;
      var16.RusherhackImpl32 = (var8 != 0);
      double var9 = 1.0;
      var16.Module_EA4702 = var9;
      double var11 = 0.0;
      var16.Module_F4C8D7 = var11;
      double var13 = 0.0;
      var16.љ = var13;
      NumberSetting var10003 = new NumberSetting<>(PlayerReference.$("5\t\u0007\u0006\u0003"), RenderImpl3.Ǥ("\u000b\\\"PxZ>\u0015,]1Fx]-QxP4P5P6A"), 1.0, 0.25, 4.0);
      NumberSetting.clampMin().scale = NumberSetting.incremental(0.01);
      int var10005 = 1;
      Setting[] var18 = new Setting[var10003];
      var10005 = true;
      var10005 = 3 ^ 3;
      boolean var10007 = true;
      var18[var10005] = var16.scale;
      IFeatureConfigurable.registerSettings(var18);
   }

   @Override
   public double getScale() {
      super.getScale();
      return (Double)Setting.getValue() * Double.doubleValue();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int[] var8 = HudElement.Rusherhack$67();
      int var20 = var5;
      ResizeableHudElement var21 = this;
      int var22 = var20;
      if (var8 == null) {
         if (var20 == 0) {
            boolean var10001 = isHoveredOverIndicator((double)var1, var3);
            if (var8 != null) {
               return (boolean)var21;
            }

            if (var10001) {
               Double var10003 = (Double)Setting.getValue();
               double var13 = Double.doubleValue();
               ((ResizeableHudElement)var10003).Module_EA4702 = var13;
               int var10005 = 3 & 5;
               double var15 = var21 - HudElement.getStartX();
               ((ResizeableHudElement)var1).Module_F4C8D7 = var15;
               double var17 = var21 - HudElement.getStartY();
               var21.љ = var17;
               boolean var10009 = true;
               double var19 = var3;
               var21.RusherhackImpl32 = (boolean)var19;
               boolean var10007 = true;
               return (var10005 != 0);
            }
         }

         var22 = var21.mouseClicked((double)var1, var3, var20);
      }

      return (var22 != 0);
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      int[] var8 = HudElement.Rusherhack$67();
      RenderContext var15 = var1;
      ResizeableHudElement var16 = this;
      if (var8 == null && isResizing() && var8 == null) {
         HudElement.getAlignment();
         if (!HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT)) {
            HudElement$Alignment var10006 = HudElement.getAlignment();
            HudElement$Alignment var13 = HudElement$Alignment.TOP_LEFT;
            HudElement.correctPosition(var10006, var13);
            HudElement$Alignment var14 = HudElement$Alignment.TOP_LEFT;
            var16.alignment = var14;
         }
      }

      var16.render(var15, var2, var4);
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      int[] var7 = HudElement.Rusherhack$67();
      ResizeableHudElement var10000 = this;
      if (var7 == null) {
         if (this.RusherhackImpl32) {
            double var8 = this - HudElement.getStartX() - this.Module_F4C8D7;
            double var10 = this - HudElement.getStartY() - this.љ;
            double var10003 = this / ElementBase.getWidth();
            var8 = Math.min(var10, this / ElementBase.getHeight());
            var8 = Math.max(this.Module_EA4702 + var8, 0.25);
            boolean var10007 = true;
            NumberSetting.setValue(var8, true ^ true, true ^ true);
         }

         var10000 = this;
      }

      var10000.mouseMoved(var1, var3);
   }

   public boolean isHoveredOverIndicator(double var1, double var3) {
      HudElement.Rusherhack$67();
      HudElement.getStartX();
      double var8 = this + ScaledElementBase.getScaledWidth() - 6.0;
      double var10004 = HudElement.getStartY();
      double var10 = this + ScaledElementBase.getScaledHeight() - 6.0;
      double var7 = var10004;
      double var14;
      int var12 = (var14 = var1 - var8) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      if (var7 == null) {
         if (var12 >= 0) {
            double var15;
            int var18 = (var15 = var1 - (var8 + 6.0)) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
            if (var7 != null) {
               return (var18 != 0);
            }

            if (var18 <= 0) {
               double var16;
               int var19 = (var16 = var3 - var10) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
               if (var7 != null) {
                  return (var19 != 0);
               }

               if (var19 >= 0) {
                  double var17;
                  int var20 = (var17 = var3 - (var10 + 6.0)) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                  if (var7 != null) {
                     return (var20 != 0);
                  }

                  if (var20 <= 0) {
                     int var13 = 3 >> 1;
                     return (3 >> 1 != 0);
                  }
               }
            }
         }

         var12 = 0;
         boolean var10006 = true;
      }

      return (var12 != 0);
   }

   @Override
   public boolean shouldUpdateAlignment() {
      int[] var3 = HudElement.Rusherhack$67();
      boolean var10000 = super.shouldUpdateAlignment();
      if (var3 == null) {
         if (var10000) {
            boolean var10001 = isResizing();
            if (var3 != null) {
               return (boolean)this;
            }

            if (!var10001) {
               int var10003 = 4 ^ 5;
               return true ^ true;
            }
         }

         var10000 = false;
         boolean var10002 = true;
      }

      return var10000;
   }

   public boolean isResizing() {
      return this.RusherhackImpl32;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      int[] var8 = HudElement.Rusherhack$67();
      int var14 = var5;
      ResizeableHudElement var15 = this;
      if (var15.RusherhackImpl32 && var14 == 0) {
         int var10001 = 2 & 5;
         boolean var10003 = true;
         int var13 = var10001;
         var15.RusherhackImpl32 = (var13 != 0);
      }

      var15.mouseReleased(var1, var3, var14);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
