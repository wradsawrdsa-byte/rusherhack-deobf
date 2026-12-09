package org.rusherhack.client.api.events.render;

import net.minecraft.class_1937;
import net.minecraft.class_4587;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer3D;

public final class EventRender3D extends EventRender {
   private final IRenderer3D ց;
   private final class_4587 Ǡ;

   public EventRender3D(IRenderer3D var1, class_4587 var2, float var3) {
      float var4 = var3;
      EventRender3D var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>(var4);
      var5.ց = var1;
      var5.Ǡ = var2;
   }

   public IRenderer3D getRenderer() {
      return this.ց;
   }

   public class_1937 getLevel() {
      return Globals.mc.field_1687;
   }

   public class_4587 getMatrixStack() {
      return this.Ǡ;
   }
}
