package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.client.Camera;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public class MixinCamera {
   @Inject(method = "setup", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setPosition(DDD)V", ordinal = 0, shift = Shift.AFTER))
   private void onCameraSetup(Level var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      MixinHelper.onCameraSetup(Camera.class.cast(this), var2, 0);
   }

   @Inject(method = "getMaxZoom", getMainArm = @At("RETURN"), cancellable = true)
   private void onGetMaxZoom(float var1, CallbackInfoReturnable<Float> var2) {
      MixinHelper.getCameraDistance(Camera.class.cast(this), var2);
   }
}
