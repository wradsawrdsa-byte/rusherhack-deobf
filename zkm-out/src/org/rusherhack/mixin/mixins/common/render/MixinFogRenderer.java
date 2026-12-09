package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.fog.FogRenderer.class_4596;
import org.joml.Vector4f;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = FogRenderer.class, priority = 500)
public class MixinFogRenderer {
   @Inject(
      method = "setupFog",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V")
   )
   private void modifyFogDataBeforeSodium(
      Camera var1,
      int var2,
      DeltaTracker var3,
      float var4,
      ClientLevel var5,
      CallbackInfoReturnable<Vector4f> var6,
      @Local FogData var7,
      @Local Vector4f var8
   ) {
      EventRenderFog var9 = MixinHelper.onSetupFog(
         class_4596.WORLD,
         var8.x,
         var8.y,
         var8.z,
         var8.w,
         var7.environmentalStart,
         var7.environmentalEnd,
         var7.renderDistanceStart,
         var7.renderDistanceEnd,
         var7.skyEnd,
         var7.cloudEnd
      );
      var8.set(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha());
      var7.environmentalStart = var9.getEnvironmentalStart();
      var7.environmentalEnd = var9.getEnvironmentalEnd();
      var7.renderDistanceStart = var9.getRenderDistanceStart();
      var7.renderDistanceEnd = var9.getRenderDistanceEnd();
      var7.skyEnd = var9.getSkyEnd();
      var7.cloudEnd = var9.getCloudEnd();
   }
}
