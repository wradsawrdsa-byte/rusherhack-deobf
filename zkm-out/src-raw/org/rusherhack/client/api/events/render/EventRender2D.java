package org.rusherhack.client.api.events.render;

import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.event.stage.Stage;

public final class EventRender2D extends EventRender {
   private final RenderContext ά;
   private final class_332 Զ;

   public RenderContext getRenderContext() {
      return this.ά;
   }

   public EventRender2D(class_332 var1, float var2) {
      float var3 = var2;
      EventRender2D var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var3);
      var4.Զ = var1;
      var4.ά = new RenderContext(var1, var3);
   }

   public class_332 getGraphics() {
      return RenderContext.graphics();
   }

   public Matrix3x2fStack getMatrixStack() {
      return class_332.method_51448();
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
