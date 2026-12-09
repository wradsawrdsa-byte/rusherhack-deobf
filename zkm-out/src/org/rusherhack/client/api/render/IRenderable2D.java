package org.rusherhack.client.api.render;

import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;

public interface IRenderable2D {
   void render(RenderContext var1, double var2, double var4);

   default void render(RenderContext var1) {
      RenderContext var11 = var1;
      double var8 = -1.0;
      double var10 = -1.0;
      render(var11, var10, var8);
   }

   default IRenderer2D getRenderer() {
      return RusherHackAPI.getRenderer2D();
   }

   default IFontRenderer getFontRenderer() {
      RusherHackAPI.fonts();
      return Fonts.getFontRenderer();
   }
}
