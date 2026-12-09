package org.rusherhack.mixin.mixins.common.world;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.class_11743;
import net.minecraft.class_1297;
import net.minecraft.class_638;
import net.minecraft.class_1297.class_5529;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin({class_638.class})
public class MixinClientLevel {
   @Inject(
      method = {"disconnect"},
      at = {@At("HEAD")}
   )
   private void onDisconnect(CallbackInfo var1) {
      MixinHelper.onDisconnect(1, var1);
   }

   @Inject(
      method = {"addEntity"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preAddEntity(class_1297 var1, CallbackInfo var2) {
      MixinHelper.onEntityAdd(var1.method_5628(), var1, var2, -1);
   }

   @Inject(
      method = {"addEntity"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void postAddEntity(class_1297 var1, CallbackInfo var2) {
      MixinHelper.onEntityAdd(var1.method_5628(), var1, var2, 1);
   }

   @Inject(
      method = {"removeEntity"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;setRemoved(Lnet/minecraft/world/entity/Entity$RemovalReason;)V",
         shift = Shift.BEFORE
      )},
      cancellable = true,
      locals = LocalCapture.CAPTURE_FAILSOFT
   )
   private void preRemoveEntity(int var1, class_5529 var2, CallbackInfo var3, class_1297 var4) {
      MixinHelper.onEntityRemove(var4, var2, var3, -1);
   }

   @Inject(
      method = {"removeEntity"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;onClientRemoval()V",
         shift = Shift.AFTER
      )},
      cancellable = true,
      locals = LocalCapture.CAPTURE_FAILSOFT
   )
   private void postRemoveEntity(int var1, class_5529 var2, CallbackInfo var3, class_1297 var4) {
      MixinHelper.onEntityRemove(var4, var2, var3, 1);
   }

   @ModifyReturnValue(
      method = {"endFlashState"},
      at = {@At("RETURN")}
   )
   private class_11743 getEndFlash(class_11743 var1) {
      return MixinHelper.getEndFlashState(var1);
   }

   @ModifyExpressionValue(
      method = {"tick"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;endFlashState:Lnet/minecraft/client/renderer/EndFlashState;",
         opcode = 180
      )}
   )
   private class_11743 tickEndFlash(class_11743 var1) {
      return MixinHelper.getEndFlashState(var1);
   }
}
