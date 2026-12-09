package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.world.entity.Mob;
import net.minecraft.client.renderer.entity.MobRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobRenderer.class)
public class MixinMobRenderer {
   @Inject(method = "shouldShowName(Lnet/minecraft/world/entity/Mob;D)Z", getMainArm = @At("RETURN"), cancellable = true)
   private void shouldShowName(Mob var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      MixinHelper.shouldShowEntityNametag(var1, var4);
   }
}
