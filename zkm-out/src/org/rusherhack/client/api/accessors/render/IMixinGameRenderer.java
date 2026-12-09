package org.rusherhack.client.api.accessors.render;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GameRenderer.class)
public interface IMixinGameRenderer {
   @Accessor("renderBlockOutline")
   void setRenderBlockOutline(boolean var1);

   @Accessor("fogRenderer")
   FogRenderer getFogRenderer();

   @Accessor("guiRenderer")
   GuiRenderer getGuiRenderer();

   @Invoker("bobView")
   void invokeBobView(PoseStack var1, float var2);

   @Invoker("getFov")
   float invokeGetFov(Camera var1, float var2, boolean var3);
}
