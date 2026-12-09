package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.client.KeyMapping;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(KeyMapping.class)
public class MixinKeyMapping {
   @Redirect(method = "releaseAll", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;release()V"))
   private static void releaseKey(KeyMapping var0) {
      MixinHelper.onReleaseKey(var0);
   }

   @Inject(method = "isDown", getMainArm = @At("RETURN"), cancellable = true)
   private void isKeyMappingDown(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isKeyMappingDown(var1, KeyMapping.class.cast(this));
   }
}
