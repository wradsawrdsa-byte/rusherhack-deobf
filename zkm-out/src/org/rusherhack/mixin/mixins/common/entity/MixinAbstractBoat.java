package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractBoat.class)
public class MixinAbstractBoat {
   @Inject(method = "setInput", getMainArm = @At("HEAD"), cancellable = true)
   private void setInput(boolean var1, boolean var2, boolean var3, boolean var4, CallbackInfo var5) {
      MixinHelper.setBoatInput(AbstractBoat.class.cast(this), var3, var4, var5);
   }
}
