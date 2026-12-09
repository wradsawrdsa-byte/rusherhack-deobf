package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_2248.class})
public class MixinBlock {
   @Inject(
      method = {"shouldRenderFace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void shouldRenderFace(class_2680 var0, class_2680 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.shouldRenderBlockFace(var0, var3);
   }

   @Inject(
      method = {"getFriction"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getBlockFriction(CallbackInfoReturnable<Float> var1) {
      MixinHelper.getBlockFriction(class_2248.class.cast(this), var1);
   }

   @Inject(
      method = {"getSpeedFactor"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getBlockSpeedFactor(CallbackInfoReturnable<Float> var1) {
      MixinHelper.getBlockSpeedFactor(class_2248.class.cast(this), var1);
   }
}
