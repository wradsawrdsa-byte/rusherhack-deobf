package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_1308;
import net.minecraft.class_927;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_927.class})
public class MixinMobRenderer {
   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/Mob;D)Z"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void shouldShowName(class_1308 var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      MixinHelper.shouldShowEntityNametag(var1, var4);
   }
}
