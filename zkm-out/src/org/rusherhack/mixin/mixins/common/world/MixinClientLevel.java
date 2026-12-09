package org.rusherhack.mixin.mixins.common.world;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.EndFlashState;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity.RemovalReason;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(ClientLevel.class)
public class MixinClientLevel {
   @Inject(method = "disconnect", getMainArm = @At("HEAD"))
   private void onDisconnect(CallbackInfo var1) {
      MixinHelper.onDisconnect(1, var1);
   }

   @Inject(method = "addEntity", getMainArm = @At("HEAD"), cancellable = true)
   private void preAddEntity(Entity var1, CallbackInfo var2) {
      MixinHelper.onEntityAdd(var1.getId(), var1, var2, -1);
   }

   @Inject(method = "addEntity", getMainArm = @At("RETURN"), cancellable = true)
   private void postAddEntity(Entity var1, CallbackInfo var2) {
      MixinHelper.onEntityAdd(var1.getId(), var1, var2, 1);
   }

   @Inject(
      method = "removeEntity",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;setRemoved(Lnet/minecraft/world/entity/Entity$RemovalReason;)V",
         shift = Shift.BEFORE
      ),
      cancellable = true,
      locals = LocalCapture.CAPTURE_FAILSOFT
   )
   private void preRemoveEntity(int var1, class_5529 var2, CallbackInfo var3, Entity var4) {
      MixinHelper.onEntityRemove(var4, var2, var3, -1);
   }

   @Inject(
      method = "removeEntity",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;onClientRemoval()V", shift = Shift.AFTER),
      cancellable = true,
      locals = LocalCapture.CAPTURE_FAILSOFT
   )
   private void postRemoveEntity(int var1, class_5529 var2, CallbackInfo var3, Entity var4) {
      MixinHelper.onEntityRemove(var4, var2, var3, 1);
   }

   @ModifyReturnValue(method = "endFlashState", getMainArm = @At("RETURN"))
   private EndFlashState getEndFlash(EndFlashState var1) {
      return MixinHelper.getEndFlashState(var1);
   }

   @ModifyExpressionValue(
      method = "tick",
      getMainArm = @At(
         value = "FIELD",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;endFlashState:Lnet/minecraft/client/renderer/EndFlashState;",
         opcode = 180
      )
   )
   private EndFlashState tickEndFlash(EndFlashState var1) {
      return MixinHelper.getEndFlashState(var1);
   }
}
