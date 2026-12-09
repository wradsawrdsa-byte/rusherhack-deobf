package org.rusherhack.client.api.events.render;

import net.minecraft.world.level.Level;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer3D;

public final class EventRender3D extends EventRender {
   private final IRenderer3D PopupWindowImpl;
   private final PoseStack Module_EE8105;

   public EventRender3D(IRenderer3D var1, PoseStack var2, float var3) {
      float var4 = var3;
      EventRender3D var5 = this;
      this(var4);
      var5.PopupWindowImpl = var1;
      var5.Module_EE8105 = var2;
   }

   public IRenderer3D getRenderer() {
      return this.PopupWindowImpl;
   }

   public Level getLevel() {
      return Globals.mc.level;
   }

   public PoseStack getMatrixStack() {
      return this.Module_EE8105;
   }
}
