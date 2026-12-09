package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_765;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_765.class})
public class MixinLightTexture {
   @ModifyArg(
      method = {"updateLightTexture"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 0
      )
   )
   private Vector3fc onGetLightmapColor(Vector3fc var1) {
      Vector3f var2 = new Vector3f(var1);
      MixinHelper.onUpdateLightmapTexture(var2);
      return var2;
   }

   @ModifyArg(
      method = {"updateLightTexture"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 1
      )
   )
   private Vector3fc onGetAmbientLightmapColor(Vector3fc var1) {
      Vector3f var2 = new Vector3f(var1);
      MixinHelper.onUpdateLightmapTexture(var2);
      return var2;
   }

   @ModifyArg(
      method = {"updateLightTexture"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 0
      )
   )
   private float getAmbientLightFactor(float var1) {
      return MixinHelper.getLightmapBrightness(var1);
   }

   @Inject(
      method = {"getBrightness(FI)F"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void getBrightness(float var0, int var1, CallbackInfoReturnable<Float> var2) {
      var2.setReturnValue(MixinHelper.getLightmapBrightness(var2.getReturnValueF()));
   }
}
