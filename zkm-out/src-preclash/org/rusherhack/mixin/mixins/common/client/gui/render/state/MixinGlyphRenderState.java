package org.rusherhack.mixin.mixins.common.client.gui.render.state;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GlyphRenderState;
import net.minecraft.client.gui.font.TextRenderable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GlyphRenderState.class)
public abstract class MixinGlyphRenderState {
   @Shadow
   public abstract TextRenderable renderable();

   @Inject(method = "textureSetup", getMainArm = @At("HEAD"), cancellable = true)
   private void textureSetup(CallbackInfoReturnable<TextureSetup> var1) {
      String var2;
      try (GpuTextureView var3 = this.renderable().textureView()) {
         var2 = var3.texture().getLabel();
      }

      if (var2 != null && var2.startsWith("rusherhack:custom_font/")) {
         var1.setReturnValue(TextureSetup.singleTextureWithLightmap(this.renderable().textureView(), RenderSystem.getSamplerCache().a(FilterMode.LINEAR)));
      }
   }
}
