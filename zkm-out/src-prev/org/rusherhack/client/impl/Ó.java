package org.rusherhack.client.impl;

import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.utils.ColorUtils;

public abstract class ó extends ElementBase implements IRenderable2D {
   private int а;
   private final ҿ Ӫ;

   public void Ɠ(IRenderer2D var1, boolean var2, double var3, int var5) {
      int var14 = var5;
      ó var16 = this;
      boolean var17 = ҿ.ɩ();
      int var13;
      int var10001 = var13 = ColorUtils.interpolateColor(var16.а, var14, 0.30000001192092896);
      var16.а = var13;
      int var15 = var10001;
      boolean var8 = var17;
      if (!var8) {
         if (var2) {
            double var18 = 0.0;
            IRenderer2D.drawRoundedRectangle((double)var16, ElementBase.getWidth(), (double)var16, ElementBase.getHeight(), var3, var15);
            return;
         }

         double var10002 = 0.0;
         IRenderer2D.drawRectangle((double)var16, ElementBase.getWidth(), (double)var16, ElementBase.getHeight(), var15);
      }
   }

   public abstract void ц();

   @Override
   public IFontRenderer getFontRenderer() {
      return IRenderable2D.getFontRenderer();
   }

   @Override
   public IRenderer2D getRenderer() {
      return IRenderable2D.getRenderer();
   }

   public ó(ҿ var1) {
      ҿ var9 = var1;
      ó var10 = this;
      int var10003 = 3 >> 1;
      super();
      boolean var10005 = true;
      int var8 = var10003;
      var10.а = var8;
      var10.Ӫ = var9;
   }

   public boolean ϕ() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
