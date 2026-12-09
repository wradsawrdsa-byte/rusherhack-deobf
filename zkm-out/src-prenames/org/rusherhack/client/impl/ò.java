package org.rusherhack.client.impl;

import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;

public final class ò extends ó {
   private final ē ϴ;

   @Override
   public boolean ϕ() {
      if (Globals.mc.field_1755 == this.ϴ) {
         int var1 = 3 & 5;
         return true & true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public ò(Ѩ var1, ē var2) {
      ē var3 = var2;
      ò var4 = this;
      this(var1);
      var4.ϴ = var3;
   }

   @Override
   public double getWidth() {
      return getHeight();
   }

   @Override
   public double getHeight() {
      int[] var3 = Ѩ.l();
      if (var3 != null && ē.Ƚ() != null) {
         double var10001 = 30.0;
         return ó.getFontRenderer() + IFontRenderer.getFontHeight() / 2.0;
      } else {
         ó.getFontRenderer();
         return IFontRenderer.getFontHeight() + 2.0;
      }
   }

   @Override
   public void ц() {
      ò var4 = this;
      class_437 var3 = Globals.mc.field_1755;
      if (Globals.mc.field_1755 != var4.ϴ) {
         ē var5 = var4.ϴ;
         ē.ʰ(var3);
         class_310.method_1507(var5);
      }
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      RenderContext var34 = var1;
      ò var36 = this;
      Ѩ.l();
      IRenderer2D var37 = ó.getRenderer();
      IFontRenderer var3 = ó.getFontRenderer();
      Matrix3x2fStack var35 = RenderContext.pose();
      ē var41 = ((ò)var34).ϴ;
      IGraphic var38 = ē.Ƚ();
      var41 = ((ò)var41).ϴ;
      String var5 = ē.getDisplayName();
      ē var8 = var41;
      if (var8 != null) {
         if (var38 != null) {
            double var9 = getHeight() / 2.0 - 12.0;
            double var43 = var9 - 3.0;
            double var15 = 24.0;
            double var17 = 24.0;
            double var19 = var43;
            double var21 = var9;
            IRenderer2D.drawGraphicRectangle(var38, var21, var19, var17, var15);
            var9 = IFontRenderer.getStringWidth(var5) * 0.6;
            double var10009 = 0.5;
            var9 = var36 + getWidth() / 2.0 - var9 / 2.0;
            Matrix3x2fStack.pushMatrix();
            Matrix3x2fStack.translate((float)var9, 28.0F);
            Matrix3x2fStack.scale(0.6F, 0.6F);
            boolean var10022 = true;
            int var22 = 3 & 5;
            int var23 = -1;
            double var25 = 0.0;
            double var27 = 0.0;
            IFontRenderer.drawString(var5, var27, var25, var23, (var22 != 0));
            Matrix3x2fStack.popMatrix();
            return;
         }

         boolean var10011 = true;
         int var28 = 3 >> 1;
         int var29 = -1;
         double var31 = 1.0;
         double var33 = 1.0;
         IFontRenderer.drawString(var5, var33, var31, var29, (var28 != 0));
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
