package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.class_638.class_5271;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_5271.class})
public class MixinClientLevelData {
   @Inject(
      method = {"getDayTime"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getDayTime(CallbackInfoReturnable<Long> var1) {
      MixinHelper.getDayTime(var1);
   }
}
