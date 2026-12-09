package org.rusherhack.mixin.mixins.common.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin({class_636.class})
public class MixinMultiPlayerGameMode {
   @Inject(
      method = {"performUseItemOn"},
      at = {@At("HEAD")}
   )
   private void preInteract(class_746 var1, class_1268 var2, class_3965 var3, CallbackInfoReturnable<class_1269> var4) {
      MixinHelper.forcePlaceItemHook(var1, var2);
   }

   @WrapOperation(
      method = {"performUseItemOn"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;useOn(Lnet/minecraft/world/item/context/UseOnContext;)Lnet/minecraft/world/InteractionResult;",
         ordinal = 1
      )}
   )
   private class_1269 onBlockPlacePrediction(class_1799 var1, class_1838 var2, Operation<class_1269> var3, @Local(argsOnly = true) class_3965 var4) {
      class_1269 var5 = (class_1269)var3.call(new Object[]{var1, var2});
      MixinHelper.onBlockPlacePacket(var2.method_20287(), var4, var5);
      return var5;
   }

   @Inject(
      method = {"destroyBlock"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/Block;playerWillDestroy(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/level/block/state/BlockState;",
         shift = Shift.AFTER
      )}
   )
   private void onDestroyBlock(class_2338 var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.onDestroyBlock(var1, var2);
   }

   @Inject(
      method = {"attack"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void preAttack(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      MixinHelper.onAttack(var1, var2, var3, -1);
   }

   @Inject(
      method = {"attack"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void postAttack(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      MixinHelper.onAttack(var1, var2, var3, 1);
   }

   @Inject(
      method = {"interact"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void preInteract(class_1657 var1, class_1297 var2, class_1268 var3, CallbackInfoReturnable<class_1269> var4) {
      MixinHelper.onInteract(var1, var2, null, var3, var4, -1);
   }

   @Inject(
      method = {"interact"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void postInteract(class_1657 var1, class_1297 var2, class_1268 var3, CallbackInfoReturnable<class_1269> var4) {
      MixinHelper.onInteract(var1, var2, null, var3, var4, 1);
   }

   @Inject(
      method = {"interactAt"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void preInteractAt(class_1657 var1, class_1297 var2, class_3966 var3, class_1268 var4, CallbackInfoReturnable<class_1269> var5) {
      MixinHelper.onInteract(var1, var2, var3, var4, var5, -1);
   }

   @Inject(
      method = {"interactAt"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void postInteractAt(class_1657 var1, class_1297 var2, class_3966 var3, class_1268 var4, CallbackInfoReturnable<class_1269> var5) {
      MixinHelper.onInteract(var1, var2, var3, var4, var5, 1);
   }

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void preStartDestroyBlock(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onHitBlock(var1, var2, var3, -1);
   }

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("RETURN")}
   )
   public void postStartDestroyBlock(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onHitBlock(var1, var2, var3, 1);
   }

   @Inject(
      method = {"continueDestroyBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preContinueDestroyBlock(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onDamageBlock(var1, var2, var3, -1);
   }

   @Inject(
      method = {"continueDestroyBlock"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/tutorial/Tutorial;onDestroyBlock(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;F)V",
         shift = Shift.BEFORE,
         ordinal = 1
      )},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void onContinueDestroyBlock(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onDamageBlock(var1, var2, var3, 0);
   }

   @Inject(
      method = {"continueDestroyBlock"},
      at = {@At("RETURN")}
   )
   private void postContinueDestroyBlock(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onDamageBlock(var1, var2, var3, 1);
   }

   @Inject(
      method = {"stopDestroyBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onStopDestroyBlock(CallbackInfo var1) {
      MixinHelper.onStopDestroyBlock(var1);
   }

   @Inject(
      method = {"releaseUsingItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void releaseUsingItem(class_1657 var1, CallbackInfo var2) {
      MixinHelper.onReleaseUseItem(var2);
   }
}
