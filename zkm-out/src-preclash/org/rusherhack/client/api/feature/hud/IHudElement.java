package org.rusherhack.client.api.feature.hud;

import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.serialize.JsonSerializable;

public interface IHudElement extends IFeatureConfigurable, IRenderable2D, IToggleable, ITickable, IDraggable, JsonSerializable {
   default boolean shouldDrawBackground() {
      int var10002 = 3 & 5;
      return true & true;
   }

   @Deprecated(forRemoval = true)
   default void renderContent(RenderContext var1, int var2, int var3) {
      int var13 = var3;
      double var10002 = var2;
      double var10 = var13;
      double var12 = var10002;
      renderContent(var1, var12, var10);
   }

   default void renderContent(RenderContext var1, double var2, double var4) {
      RenderContext var14 = var1;
      int var10002 = (int)var2;
      int var12 = (int)var4;
      int var13 = var10002;
      renderContent(var14, var13, var12);
   }
}
