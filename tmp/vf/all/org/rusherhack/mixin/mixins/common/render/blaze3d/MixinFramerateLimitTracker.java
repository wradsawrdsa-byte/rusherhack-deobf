package org.rusherhack.mixin.mixins.common.render.blaze3d;

import net.minecraft.class_9919;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_9919.class})
public class MixinFramerateLimitTracker {
   @Inject(
      method = {"getFramerateLimit"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getFramerateLimit(CallbackInfoReturnable<Integer> var1) {
      MixinHelper.getFramerateLimit(var1);
   }
}
