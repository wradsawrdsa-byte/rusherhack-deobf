package org.rusherhack.mixin.mixins.common.world.item;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.class_10124;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_10124.class})
public class MixinConsumable {
   @WrapWithCondition(
      method = {"emitParticlesAndSounds"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;spawnItemParticles(Lnet/minecraft/world/item/ItemStack;I)V"
      )}
   )
   private boolean hasConsumeParticles(class_1309 var1, class_1799 var2, int var3) {
      return MixinHelper.shouldAddEatEffect();
   }
}
