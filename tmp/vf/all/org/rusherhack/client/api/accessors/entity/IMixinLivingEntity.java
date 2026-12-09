package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1309.class})
public interface IMixinLivingEntity {
   @Accessor("noJumpDelay")
   int getNoJumpDelay();

   @Accessor("noJumpDelay")
   void setNoJumpDelay(int var1);

   @Accessor("attackStrengthTicker")
   int getAttackStrengthTicker();

   @Invoker("calculateFallDamage")
   int invokeCalculateFallDamage(double var1, float var3);
}
