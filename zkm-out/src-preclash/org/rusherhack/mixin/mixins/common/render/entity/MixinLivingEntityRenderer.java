package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public class MixinLivingEntityRenderer {
   @Shadow
   public EntityModel<?> model;

   @Inject(method = "shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z", getMainArm = @At("RETURN"), cancellable = true)
   private void shouldShowName(LivingEntity var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      MixinHelper.shouldShowEntityNametag(var1, var4);
   }
}
