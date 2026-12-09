package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.world.phys.AABB;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.Particle;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleEngine.class)
public class MixinParticleEngine {
   @Shadow
   public ClientLevel level;

   @Inject(method = "createParticle", getMainArm = @At("HEAD"), cancellable = true)
   public void createParticle(
      ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12, CallbackInfoReturnable<Particle> var14
   ) {
      MixinHelper.addParticle(var1, var2, var4, var6, var14);
   }

   @Inject(method = "add", getMainArm = @At("HEAD"), cancellable = true)
   public void add(Particle var1, CallbackInfo var2) {
      AABB var3 = var1.getBoundingBox();
      double var4 = var3.maxX - (var3.maxX - var3.minX) / 2.0;
      double var6 = var3.maxZ - (var3.maxZ - var3.minZ) / 2.0;
      MixinHelper.addParticle(var1, var4, var3.minY, var6, var2);
   }
}
