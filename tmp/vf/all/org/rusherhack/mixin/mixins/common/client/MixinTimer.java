package org.rusherhack.mixin.mixins.common.client;

import net.minecraft.class_9779.class_9781;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_9781.class})
public class MixinTimer {
   @Shadow
   private float field_51958;

   @Inject(
      method = {"advanceGameTime"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/DeltaTracker$Timer;lastMs:J",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void advanceTime(long var1, CallbackInfoReturnable<Integer> var3) {
      this.field_51958 = this.field_51958 * MixinHelper.getTimerSpeed();
   }
}
