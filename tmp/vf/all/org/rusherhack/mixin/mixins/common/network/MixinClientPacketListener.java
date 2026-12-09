package org.rusherhack.mixin.mixins.common.network;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_11749;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_2749;
import net.minecraft.class_6012;
import net.minecraft.class_634;
import net.minecraft.class_638;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public class MixinClientPacketListener {
   @Inject(
      method = {"sendChat"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void sendChat(String var1, CallbackInfo var2) {
      MixinHelper.sendChatMessage(var1, var2, class_634.class.cast(this));
   }

   @Inject(
      method = {"sendCommand"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void sendCommand(String var1, CallbackInfo var2) {
      MixinHelper.sendChatCommand(var1, var2, class_634.class.cast(this));
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void onDisconnect(CallbackInfo var1) {
      MixinHelper.onDisconnect(1, var1);
   }

   @Inject(
      method = {"handleSetHealth"},
      at = {@At("RETURN")}
   )
   private void handleSetHealth(class_2749 var1, CallbackInfo var2) {
      MixinHelper.onHealthUpdate(var1.method_11833());
   }

   @WrapOperation(
      method = {"handleExplosion"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"
      )}
   )
   private void addExplosionParticle(
      class_638 var1, class_2394 var2, double var3, double var5, double var7, double var9, double var11, double var13, Operation<Void> var15
   ) {
      if (MixinHelper.shouldAddExplosionEffect()) {
         var15.call(new Object[]{var1, var2, var3, var5, var7, var9, var11, var13});
      }
   }

   @WrapOperation(
      method = {"handleExplosion"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;trackExplosionEffects(Lnet/minecraft/world/phys/Vec3;FILnet/minecraft/util/random/WeightedList;)V"
      )}
   )
   private void trackExplosionEffect(class_638 var1, class_243 var2, float var3, int var4, class_6012<class_11749> var5, Operation<Void> var6) {
      if (MixinHelper.shouldAddExplosionEffect()) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }
}
