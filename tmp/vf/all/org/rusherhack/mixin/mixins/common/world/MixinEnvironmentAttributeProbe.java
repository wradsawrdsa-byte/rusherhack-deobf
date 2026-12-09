package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.class_12197;
import net.minecraft.class_12202;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_12202.class})
public class MixinEnvironmentAttributeProbe {
   @Inject(
      method = {"getValue"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private <Value> void getValue(class_12197<Value> var1, float var2, CallbackInfoReturnable<Value> var3) {
      MixinHelper.getEnvironmentAttribute(var1, var3);
   }
}
