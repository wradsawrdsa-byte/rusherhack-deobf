package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Pig.class)
public class MixinPig {
   @Inject(method = "getControllingPassenger", getMainArm = @At("HEAD"), cancellable = true)
   public void getControllingPassenger(CallbackInfoReturnable<LivingEntity> var1) {
      MixinHelper.getPigPassenger(Pig.class.cast(this), var1);
   }

   @Inject(method = "getRiddenInput", getMainArm = @At("HEAD"), cancellable = true)
   public void getRiddenInput(Player var1, Vec3 var2, CallbackInfoReturnable<Vec3> var3) {
      MixinHelper.getPigInput(Pig.class.cast(this), var3);
   }
}
