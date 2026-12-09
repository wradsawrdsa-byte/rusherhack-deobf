package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenEffectRenderer.class)
public class MixinScreenEffectRenderer {
   @Inject(method = "renderItemActivationAnimation", getMainArm = @At("HEAD"), cancellable = true)
   private void preRenderItemActivationAnimation(PoseStack var1, float var2, SubmitNodeCollector var3, CallbackInfo var4) {
      MixinHelper.onRenderEffect(var4, 0);
   }

   @Inject(method = "renderTex", getMainArm = @At("HEAD"), cancellable = true)
   private static void preRenderTex(TextureAtlasSprite var0, PoseStack var1, MultiBufferSource var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 2);
   }

   @Inject(method = "renderWater", getMainArm = @At("HEAD"), cancellable = true)
   private static void preRenderWater(Minecraft var0, PoseStack var1, MultiBufferSource var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 2);
   }

   @Inject(method = "renderFire", getMainArm = @At("HEAD"), cancellable = true)
   private static void preRenderFire(PoseStack var0, MultiBufferSource var1, TextureAtlasSprite var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 2);
   }
}
