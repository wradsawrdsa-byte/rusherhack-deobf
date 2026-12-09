package org.rusherhack.client.api.events.render;

import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.event.stage.Stage;

public final class EventRender2D extends EventRender {
   private final RenderContext ShortListHudElementImpl2;
   private final GuiGraphics member_0536;

   public RenderContext getRenderContext() {
      return this.ShortListHudElementImpl2;
   }

   public EventRender2D(GuiGraphics var1, float var2) {
      float var3 = var2;
      EventRender2D var4 = this;
      this(var3);
      var4.member_0536 = var1;
      var4.ShortListHudElementImpl2 = new RenderContext(var1, var3);
   }

   public GuiGraphics getGraphics() {
      return RenderContext.graphics();
   }

   public Matrix3x2fStack getMatrixStack() {
      return GuiGraphics.pose();
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
