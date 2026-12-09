package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.class_1308;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1308.class})
public class MixinMob {
   @Inject(
      method = {"isSaddled"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void isSaddled(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isMobSaddled(var1);
   }
}
