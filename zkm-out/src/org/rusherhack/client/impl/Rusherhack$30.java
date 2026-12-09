package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;

public final class Rusherhack$30 extends ClickableImpl {
   public double BooleanSetting$8;
   public final float member_04C2;
   public double C_03CE;
   public boolean C_0293;

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var13 = var5;
      Rusherhack$30 var14 = this;
      int var12;
      int var15 = var12 = 4 ^ 5;
      var14.C_0293 = (var12 != 0);
      var14.mouseClicked(var1, var3, var13);
      boolean var10002 = true;
      return (var15 != 0);
   }

   @Override
   public double method_01A3() {
      return this.member_04C2;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      Rusherhack$30 var13 = this;
      int var10001 = 2 & 5;
      boolean var10003 = true;
      int var12 = var10001;
      var13.C_0293 = (var12 != 0);
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      boolean var8;
      Rusherhack$30 var9;
      float var10;
      label49: {
         Rusherhack$30 var30;
         label52: {
            var8 = ClickableImpl.Rusherhack$105();
            var9 = this;
            IRenderer2D var26 = ClickableImpl.getRenderer();
            var25 = var9.member_01A2.CommandImpl6;
            var10 = var9.member_01A2.member_0126.member_012C;
            var10001 = var9.C_0293;
            label47:
            if (!var8) {
               if (var9.C_0293) {
                  var10001 = var25;
                  boolean var10002 = ColorSetting.isRainbow();
                  if (var8) {
                     break label47;
                  }

                  if (var10002) {
                     int var10003 = 3 ^ 3;
                     boolean var10005 = true;
                     int var19 = var10003;
                     var9.C_0293 = (var19 != 0);
                  }
               }

               var30 = var9;
               if (var8) {
                  break label52;
               }

               var10001 = var9.C_0293;
            }

            if (var10001 == false) {
               break label49;
            }

            var30 = var9;
         }

         member_0549 var31 = var30.member_01A2;
         double var11 = PanelItemBaseImpl.EventImpl11();
         var31 = ((ClickableImpl)var31).member_01A2;
         double var13 = PanelItemBaseImpl.member_00FC() + var9.member_0194;
         var2 = MathUtils.clamp(var2 - var11, 0.0, var9.member_04C2);
         var4 = MathUtils.clamp(var4 - var13, 0.0, var9.member_04C2);
         double var20 = var2;
         var9.C_03CE = var20;
         double var22 = var4;
         ((Rusherhack$30)var31).BooleanSetting$8 = var22;
         new Color();
         this(Rusherhack$156.RusherhackImpl11(var2, var4));
         int var24 = ColorSetting.getAlpha();
         Setting.setValue(ColorUtils.transparency((Color)var25, var24));
      }

      double var10004 = 0.0;
      double var10006 = 0.0;
      IRenderer2D.drawRectangle(0.0, var9.member_0194, var9.member_04C2, var9.member_04C2, Color.HSBtoRGB(var10, 1.0F, 1.0F));
      double var10009 = var9.member_04C2;
      double var10011 = var9.member_04C2;
      double var10012 = var9.member_04C2;
      Color var10013 = Color.WHITE;
      double var10014 = (double)Color.getRGB();
      Color var10015 = Color.WHITE;
      int var10016 = Color.getRGB();
      int var10017 = 5 >> 3;
      boolean var10019 = true;
      IRenderer2D.drawGradientRectangle(
         var10009, 0.0, var10011, var10012, (double)var10013, var10014, (int)var10015, ColorUtils.transparency(var10016, var10017)
      );
      var10011 = var9.member_0194 + var9.member_04C2;
      var10012 = var9.member_04C2;
      double var38 = var9.member_04C2;
      Color var40 = Color.WHITE;
      int var41 = Color.getRGB();
      var10016 = 2 & 5;
      boolean var10018 = true;
      IRenderer2D.drawGradientRectangle(
         0.0, var10011, var10012, var38, (double)var40, (double)ColorUtils.transparency(var41, var10016), (int)Color.BLACK, Color.getRGB()
      );
      double[] var29;
      double[] var10010 = var29 = member_0156();
      int var35 = 2 & 5;
      boolean var39 = true;
      double var33 = var10010[var35];
      int var42 = 4 ^ 5;
      var10011 = var9.member_0194 + var29[4 ^ 5];
      boolean var44 = true;
      IRenderer2D.drawCircleOutline(var33, var10011, 1.5, 0.5F, -1);
      if (!Setting.ResizeableWindowImpl3()) {
         ClickableImpl.field_020C(!var8);
      }
   }

   public double[] member_0156() {
      boolean var3 = ClickableImpl.member_0417();
      Rusherhack$30 var4 = this;
      ColorSetting var5 = var4.member_01A2.CommandImpl6;
      if (ColorSetting.isRainbow()) {
         ColorSetting.getRed();
         float[] var6 = Color.RGBtoHSB(ColorSetting.getGreen(), (int)var5, ColorSetting.getBlue(), (float[])null);
         int var10006 = 1;
         double[] var10004 = new double[2];
         var10006 = true;
         var10006 = 5 >> 3;
         int var10008 = 1;
         int var10011 = 4 ^ 5;
         var10004[var10006] = var4.member_04C2 * var6[4 ^ 5];
         var10006 = 3 >> 1;
         var10008 = 3 >> 1;
         boolean var10012 = true;
         var10004[var10006] = var4.member_04C2 * (1.0F - var6[2]);
         return var10004;
      } else {
         int var10003 = 1;
         double[] var10001 = new double[2];
         var10003 = true;
         var10003 = 3 >> 2;
         int var10005 = 1;
         var10001[var10003] = var4.C_03CE;
         var10005 = 3 & 5;
         var10001[3 & 5] = var4.BooleanSetting$8;
         return var10001;
      }
   }

   public Rusherhack$30(member_0549 var1, int var2, member_0549 var3) {
      member_0549 var13 = var3;
      Rusherhack$30 var14 = this;
      int var10005 = 3 ^ 3;
      this(var1, var2, var13);
      boolean var10007 = true;
      int var10 = var10005;
      var14.C_0293 = (var10 != 0);
      double var11 = 0.0;
      var14.BooleanSetting$8 = var11;
      var14.member_01A2.member_04C2 = (float)(PanelItemBaseImpl.getWidth() - 2.0);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
