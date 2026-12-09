package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_1309;
import net.minecraft.class_583;
import net.minecraft.class_922;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_922.class})
public class MixinLivingEntityRenderer {
   @Shadow
   protected class_583<?> field_4737;

   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void shouldShowName(class_1309 var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      MixinHelper.shouldShowEntityNametag(var1, var4);
   }
}
