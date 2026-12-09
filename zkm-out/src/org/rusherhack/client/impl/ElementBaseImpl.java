package org.rusherhack.client.impl;

import net.minecraft.IdentifierException;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.utils.ColorUtils;

public abstract class ElementBaseImpl extends ElementBase implements IRenderable2D {
   private int C_0430;
   private final RusherhackImpl11 member_04EA;

   public void member_0193(IRenderer2D var1, boolean var2, double var3, int var5) {
      int var14 = var5;
      ElementBaseImpl var16 = this;
      boolean var17 = RusherhackImpl11.field_0269();
      int var13;
      int var10001 = var13 = ColorUtils.interpolateColor(var16.C_0430, var14, 0.30000001192092896);
      var16.C_0430 = var13;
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

   public abstract void Module_CC334E();

   @Override
   public IFontRenderer getFontRenderer() {
      return IRenderable2D.getFontRenderer();
   }

   @Override
   public IRenderer2D getRenderer() {
      return IRenderable2D.getRenderer();
   }

   public ElementBaseImpl(RusherhackImpl11 var1) {
      RusherhackImpl11 var9 = var1;
      ElementBaseImpl var10 = this;
      int var10003 = 3 >> 1;
      super();
      boolean var10005 = true;
      int var8 = var10003;
      var10.C_0430 = var8;
      var10.member_04EA = var9;
   }

   public boolean Rusherhack() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }
}
