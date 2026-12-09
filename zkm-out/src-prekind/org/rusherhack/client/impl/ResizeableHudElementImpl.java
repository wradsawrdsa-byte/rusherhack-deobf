package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;

public final class ResizeableHudElementImpl extends ResizeableHudElement {
   @Override
   public double getHeight() {
      return 64.0;
   }

   public ResizeableHudElementImpl() {
      super(RusherhackImpl25.C_0121("U0t<}<i2'\u0001b&s"));
   }

   @Override
   public void renderContent(RenderContext var1, double var2, double var4) {
      IGraphic var19 = RusherhackImpl39.EventCancellable$4;
      IRenderable2D.getRenderer();
      double var12 = 64.0;
      double var14 = 64.0;
      double var16 = 0.0;
      double var18 = 0.0;
      IRenderer2D.drawGraphicRectangle(var19, var18, var16, var14, var12);
   }

   @Override
   public double getWidth() {
      return 64.0;
   }

   private static String e(byte[] var0) {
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
