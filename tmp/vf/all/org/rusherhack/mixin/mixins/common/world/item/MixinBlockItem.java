package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_2680;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1747.class})
public class MixinBlockItem {
   @Inject(
      method = {"placeBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onPlaceBlock(class_1750 var1, class_2680 var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onPlaceBlock(var1, var2, var3);
   }
}
