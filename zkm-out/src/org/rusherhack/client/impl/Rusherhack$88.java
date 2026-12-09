package org.rusherhack.client.impl;

import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;

public final class Rusherhack$88 extends ElementBaseImpl {
   private final GlobalsImpl8 member_03F4;

   @Override
   public boolean Rusherhack() {
      if (Globals.mc.screen == this.member_03F4) {
         int var1 = 3 & 5;
         return true & true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public Rusherhack$88(member_0468 var1, GlobalsImpl8 var2) {
      GlobalsImpl8 var3 = var2;
      Rusherhack$88 var4 = this;
      this(var1);
      var4.member_03F4 = var3;
   }

   @Override
   public double getWidth() {
      return getHeight();
   }

   @Override
   public double getHeight() {
      int[] var3 = member_0468.l();
      if (var3 != null && GlobalsImpl8.reloadCommand() != null) {
         double var10001 = 30.0;
         return ElementBaseImpl.getFontRenderer() + IFontRenderer.getFontHeight() / 2.0;
      } else {
         ElementBaseImpl.getFontRenderer();
         return IFontRenderer.getFontHeight() + 2.0;
      }
   }

   @Override
   public void Module_CC334E() {
      Rusherhack$88 var4 = this;
      Screen var3 = Globals.mc.screen;
      if (Globals.mc.screen != var4.member_03F4) {
         GlobalsImpl8 var5 = var4.member_03F4;
         GlobalsImpl8.C_02B0(var3);
         Minecraft.setScreen(var5);
      }
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      RenderContext var34 = var1;
      Rusherhack$88 var36 = this;
      member_0468.l();
      IRenderer2D var37 = ElementBaseImpl.getRenderer();
      IFontRenderer var3 = ElementBaseImpl.getFontRenderer();
      Matrix3x2fStack var35 = RenderContext.pose();
      GlobalsImpl8 var41 = ((Rusherhack$88)var34).member_03F4;
      IGraphic var38 = GlobalsImpl8.reloadCommand();
      var41 = ((Rusherhack$88)var41).member_03F4;
      String var5 = GlobalsImpl8.getDisplayName();
      GlobalsImpl8 var8 = var41;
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

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
