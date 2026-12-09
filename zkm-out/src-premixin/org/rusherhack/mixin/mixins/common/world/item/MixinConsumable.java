package org.rusherhack.mixin.mixins.common.world.item;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Consumable.class)
public class MixinConsumable {
   @WrapWithCondition(
      method = "emitParticlesAndSounds",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;spawnItemParticles(Lnet/minecraft/world/item/ItemStack;I)V")
   )
   private boolean hasConsumeParticles(LivingEntity var1, ItemStack var2, int var3) {
      return MixinHelper.shouldAddEatEffect();
   }
}
