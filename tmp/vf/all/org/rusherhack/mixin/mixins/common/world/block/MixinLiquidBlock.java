package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2404;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_2404.class})
public class MixinLiquidBlock {
   @Inject(
      method = {"getShape"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getShape(class_2680 var1, class_1922 var2, class_2338 var3, class_3726 var4, CallbackInfoReturnable<class_265> var5) {
      MixinHelper.getLiquidBlockShape(var1, var2, var3, var4, var5);
   }
}
