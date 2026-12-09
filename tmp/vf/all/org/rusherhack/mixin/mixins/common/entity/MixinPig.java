package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.class_1309;
import net.minecraft.class_1452;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1452.class})
public class MixinPig {
   @Inject(
      method = {"getControllingPassenger"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getControllingPassenger(CallbackInfoReturnable<class_1309> var1) {
      MixinHelper.getPigPassenger(class_1452.class.cast(this), var1);
   }

   @Inject(
      method = {"getRiddenInput"},
      at = {@At("HEAD")},
      cancellable = true
   )
   protected void getRiddenInput(class_1657 var1, class_243 var2, CallbackInfoReturnable<class_243> var3) {
      MixinHelper.getPigInput(class_1452.class.cast(this), var3);
   }
}
