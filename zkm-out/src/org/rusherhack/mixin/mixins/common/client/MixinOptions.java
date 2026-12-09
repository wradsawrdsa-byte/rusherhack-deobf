package org.rusherhack.mixin.mixins.common.client;

import net.minecraft.client.Options;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Options.class)
public class MixinOptions {
   @Inject(method = "<init>", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;load()V", shift = Shift.BEFORE))
   private void init(CallbackInfo var1) {
      MixinHelper.initOptions(Options.class.cast(this));
   }
}
