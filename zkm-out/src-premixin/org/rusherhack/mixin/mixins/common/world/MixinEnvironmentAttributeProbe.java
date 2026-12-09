package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnvironmentAttributeProbe.class)
public class MixinEnvironmentAttributeProbe {
   @Inject(method = "getValue", getMainArm = @At("RETURN"), cancellable = true)
   private <Value> void getValue(EnvironmentAttribute<Value> var1, float var2, CallbackInfoReturnable<Value> var3) {
      MixinHelper.getEnvironmentAttribute(var1, var3);
   }
}
