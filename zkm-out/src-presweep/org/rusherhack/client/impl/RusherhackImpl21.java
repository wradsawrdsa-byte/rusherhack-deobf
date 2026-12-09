package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.utils.ColorUtils;

public final class RusherhackImpl21 extends RusherhackImpl41<ColorSetting> {
   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = ResizeableWindow$2.Д();
      int var9 = var5;
      RusherhackImpl21 var10 = this;
      int var11 = var9;
      if (var8) {
         if (var9 == 0) {
            PanelItemBaseImpl.c();
            boolean var10002 = List.isEmpty();
            if (!var8) {
               return (boolean)var10;
            }

            if (!var10002) {
               boolean var10003 = PanelItemBaseImpl.CommandImpl14(var1, var3);
               if (!var8) {
                  return (boolean)var10;
               }

               if (var10003) {
                  var9 = 3 >> 1;
               }
            }
         }

         var11 = var10.mouseClicked(var1, var3, var9);
      }

      return (var11 != 0);
   }

   @Override
   public boolean BooleanSetting$7() {
      return super.BooleanSetting$7();
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      RusherhackImpl21 var8 = this;
      PanelItemBase.getPanel();
      IRenderer2D var14 = PanelBase.getRenderer();
      PanelBase var10005 = PanelItemBase.getPanel();
      PanelBase.getFontRenderer();
      int var13 = Z.CommandImpl(var2, var4);
      ((Ȣ)var10005).Rusherhack$146 = var13;
      var8.render(var1, var2, var4);
      double var10007 = PanelItemBaseImpl.getWidth() - 22.0;
      double var10008 = 2.0;
      IRenderer2D.drawOutlinedRectangle(
         8.0,
         (double)1.0F,
         (double)((ColorSetting)var8.Module_653C6C),
         (double)ColorSetting.getValue(),
         (float)ColorUtils.transparency(Color.getRGB(), 1.0F),
         (int)Color.BLACK,
         Color.getRGB()
      );
   }

   public RusherhackImpl21(PanelBase<?> var1, PanelItemBaseImpl var2, ColorSetting var3) {
      boolean var6 = ResizeableWindow$2.Д();
      ColorSetting var7 = var3;
      RusherhackImpl21 var8 = this;
      this(var1, var2, var7);
      PanelItemBase.addSubItem(new Չ(var1, var8, var7));
      ColorSetting var10002 = ColorSetting.isThemeSyncAllowed();
      if (var6) {
         if (var10002 != false) {
            PanelItemBase.addSubItem(new C_026D(var1, var8, var7));
         }

         var10002 = var7;
         ColorSetting.isRainbowAllowed();
      }

      if (var10002 != false) {
         PanelItemBase.addSubItem(new Q(var1, var8, var7));
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
