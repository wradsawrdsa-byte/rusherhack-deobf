package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;

public abstract class RusherhackImpl36 extends ElementBaseImpl {
   @Override
   public double getWidth() {
      ElementBaseImpl.getFontRenderer();
      return IFontRenderer.getStringWidth(GlobalsImpl15()) + 4.0;
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      ElementBaseImpl.getFontRenderer();
      String var10003 = GlobalsImpl15();
      boolean var10008 = true;
      int var12 = -1;
      double var14 = 1.5;
      double var16 = 2.0;
      IFontRenderer.drawString(var10003, var16, var14, var12);
   }

   @Override
   public double getHeight() {
      ElementBaseImpl.getFontRenderer();
      return IFontRenderer.getFontHeight() + 2.0;
   }

   public RusherhackImpl36(RusherhackImpl11 var1) {
      RusherhackImpl11 var2 = var1;
      RusherhackImpl36 var3 = this;
      this(var2);
   }

   public abstract String GlobalsImpl15();
}
