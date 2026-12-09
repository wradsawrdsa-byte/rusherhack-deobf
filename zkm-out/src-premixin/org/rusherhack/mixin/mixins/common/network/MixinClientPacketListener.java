package org.rusherhack.mixin.mixins.common.network;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.particles.ExplosionParticleInfo;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;
import net.minecraft.util.random.WeightedList;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class MixinClientPacketListener {
   @Inject(method = "sendChat", getMainArm = @At("HEAD"), cancellable = true)
   private void sendChat(String var1, CallbackInfo var2) {
      MixinHelper.sendChatMessage(var1, var2, ClientPacketListener.class.cast(this));
   }

   @Inject(method = "sendCommand", getMainArm = @At("HEAD"), cancellable = true)
   private void sendCommand(String var1, CallbackInfo var2) {
      MixinHelper.sendChatCommand(var1, var2, ClientPacketListener.class.cast(this));
   }

   @Inject(method = "close", getMainArm = @At("HEAD"))
   private void onDisconnect(CallbackInfo var1) {
      MixinHelper.onDisconnect(1, var1);
   }

   @Inject(method = "handleSetHealth", getMainArm = @At("RETURN"))
   private void handleSetHealth(ClientboundSetHealthPacket var1, CallbackInfo var2) {
      MixinHelper.onHealthUpdate(var1.getHealth());
   }

   @WrapOperation(
      method = "handleExplosion",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V")
   )
   private void addExplosionParticle(
      ClientLevel var1, ParticleOptions var2, double var3, double var5, double var7, double var9, double var11, double var13, Operation<Void> var15
   ) {
      if (MixinHelper.shouldAddExplosionEffect()) {
         var15.call(new Object[]{var1, var2, var3, var5, var7, var9, var11, var13});
      }
   }

   @WrapOperation(
      method = "handleExplosion",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;trackExplosionEffects(Lnet/minecraft/world/phys/Vec3;FILnet/minecraft/util/random/WeightedList;)V"
      )
   )
   private void trackExplosionEffect(ClientLevel var1, Vec3 var2, float var3, int var4, WeightedList<ExplosionParticleInfo> var5, Operation<Void> var6) {
      if (MixinHelper.shouldAddExplosionEffect()) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }
}
