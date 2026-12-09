package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;

public abstract class ъ extends ó {
   @Override
   public double getWidth() {
      ó.getFontRenderer();
      return IFontRenderer.getStringWidth(ɤ()) + 4.0;
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      ó.getFontRenderer();
      String var10003 = ɤ();
      boolean var10008 = true;
      int var12 = -1;
      double var14 = 1.5;
      double var16 = 2.0;
      IFontRenderer.drawString(var10003, var16, var14, var12);
   }

   @Override
   public double getHeight() {
      ó.getFontRenderer();
      return IFontRenderer.getFontHeight() + 2.0;
   }

   public ъ(ҿ var1) {
      ҿ var2 = var1;
      ъ var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>(var2);
   }

   public abstract String ɤ();
}
