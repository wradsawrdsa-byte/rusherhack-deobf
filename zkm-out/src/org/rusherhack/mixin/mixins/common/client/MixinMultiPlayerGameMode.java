package org.rusherhack.mixin.mixins.common.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(MultiPlayerGameMode.class)
public class MixinMultiPlayerGameMode {
   @Inject(method = "performUseItemOn", getMainArm = @At("HEAD"))
   private void preInteract(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      MixinHelper.forcePlaceItemHook(var1, var2);
   }

   @WrapOperation(
      method = "performUseItemOn",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;useOn(Lnet/minecraft/world/item/context/UseOnContext;)Lnet/minecraft/world/InteractionResult;",
         ordinal = 1
      )
   )
   private InteractionResult onBlockPlacePrediction(ItemStack var1, UseOnContext var2, Operation<InteractionResult> var3, @Local(argsOnly = true) BlockHitResult var4) {
      InteractionResult var5 = (InteractionResult)var3.call(new Object[]{var1, var2});
      MixinHelper.onBlockPlacePacket(var2.getHand(), var4, var5);
      return var5;
   }

   @Inject(
      method = "destroyBlock",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/Block;playerWillDestroy(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/level/block/state/BlockState;",
         shift = Shift.AFTER
      )
   )
   private void onDestroyBlock(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.onDestroyBlock(var1, var2);
   }

   @Inject(
      method = "attack",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift = Shift.BEFORE),
      cancellable = true
   )
   private void preAttack(Player var1, Entity var2, CallbackInfo var3) {
      MixinHelper.onAttack(var1, var2, var3, -1);
   }

   @Inject(method = "attack", getMainArm = @At("RETURN"), cancellable = true)
   private void postAttack(Player var1, Entity var2, CallbackInfo var3) {
      MixinHelper.onAttack(var1, var2, var3, 1);
   }

   @Inject(
      method = "interact",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift = Shift.BEFORE),
      cancellable = true
   )
   private void preInteract(Player var1, Entity var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      MixinHelper.onInteract(var1, var2, null, var3, var4, -1);
   }

   @Inject(method = "interact", getMainArm = @At("RETURN"), cancellable = true)
   private void postInteract(Player var1, Entity var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      MixinHelper.onInteract(var1, var2, null, var3, var4, 1);
   }

   @Inject(
      method = "interactAt",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift = Shift.BEFORE),
      cancellable = true
   )
   private void preInteractAt(Player var1, Entity var2, EntityHitResult var3, InteractionHand var4, CallbackInfoReturnable<InteractionResult> var5) {
      MixinHelper.onInteract(var1, var2, var3, var4, var5, -1);
   }

   @Inject(method = "interactAt", getMainArm = @At("RETURN"), cancellable = true)
   private void postInteractAt(Player var1, Entity var2, EntityHitResult var3, InteractionHand var4, CallbackInfoReturnable<InteractionResult> var5) {
      MixinHelper.onInteract(var1, var2, var3, var4, var5, 1);
   }

   @Inject(method = "startDestroyBlock", getMainArm = @At("HEAD"), cancellable = true)
   public void preStartDestroyBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onHitBlock(var1, var2, var3, -1);
   }

   @Inject(method = "startDestroyBlock", getMainArm = @At("RETURN"))
   public void postStartDestroyBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onHitBlock(var1, var2, var3, 1);
   }

   @Inject(method = "continueDestroyBlock", getMainArm = @At("HEAD"), cancellable = true)
   private void preContinueDestroyBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onDamageBlock(var1, var2, var3, -1);
   }

   @Inject(
      method = "continueDestroyBlock",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/tutorial/Tutorial;onDestroyBlock(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;F)V",
         shift = Shift.BEFORE,
         ordinal = 1
      ),
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void onContinueDestroyBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onDamageBlock(var1, var2, var3, 0);
   }

   @Inject(method = "continueDestroyBlock", getMainArm = @At("RETURN"))
   private void postContinueDestroyBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onDamageBlock(var1, var2, var3, 1);
   }

   @Inject(method = "stopDestroyBlock", getMainArm = @At("HEAD"), cancellable = true)
   private void onStopDestroyBlock(CallbackInfo var1) {
      MixinHelper.onStopDestroyBlock(var1);
   }

   @Inject(method = "releaseUsingItem", getMainArm = @At("HEAD"), cancellable = true)
   public void releaseUsingItem(Player var1, CallbackInfo var2) {
      MixinHelper.onReleaseUseItem(var2);
   }
}
