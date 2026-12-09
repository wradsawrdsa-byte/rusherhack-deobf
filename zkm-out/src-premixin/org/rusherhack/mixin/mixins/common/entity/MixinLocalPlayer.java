package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LocalPlayer.class, priority = 999)
public abstract class MixinLocalPlayer {
   @Shadow
   public ClientInput input;

   @Shadow
   public abstract boolean isCrouching();

   @ModifyExpressionValue(
      method = "handlePortalTransitionEffect",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;isAllowedInPortal()Z"),
      require = 0
   )
   private boolean isPauseScreen(boolean var1) {
      return MixinHelper.isUsingPortalGui() ? true : var1;
   }

   @Inject(method = "isControlledCamera", getMainArm = @At("HEAD"), cancellable = true)
   private void isPlayerControllingCamera(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isPlayerControllingCamera(LocalPlayer.class.cast(this), var1);
   }

   @ModifyExpressionValue(method = "canStartSprinting", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isFallFlying()Z"))
   private boolean canStartSprintingElytraFlyingCheck(boolean var1) {
      return MixinHelper.canStartSprintingWhileElytraFlying(false) ? false : var1;
   }

   @ModifyExpressionValue(
      method = "canStartSprinting",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isSlowDueToUsingItem()Z")
   )
   private boolean shouldStopSprintingElytraFlyingCheck2(boolean var1) {
      return MixinHelper.canStartSprintingWhileElytraFlying(false) ? false : var1;
   }

   @Inject(method = "isUsingItem", getMainArm = @At("RETURN"), cancellable = true)
   private void isUsingItem(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.multiTaskHook(0, var1);
      MixinHelper.noSlowHook(0, var1);
   }

   @Inject(method = "aiStep", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;canStartSprinting()Z", shift = Shift.BEFORE))
   private void preStartSprint(CallbackInfo var1) {
      MixinHelper.noSlowHook(-1, var1);
   }

   @Inject(method = "aiStep", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;canStartSprinting()Z", shift = Shift.AFTER))
   private void postStartSprint(CallbackInfo var1) {
      MixinHelper.noSlowHook(1, var1);
   }

   @ModifyExpressionValue(method = "modifyInput", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"))
   private boolean isUsingItem(boolean var1) {
      return MixinHelper.isUsingNoSlowItems() ? false : var1;
   }

   @ModifyExpressionValue(method = "modifyInput", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isMovingSlowly()Z"))
   private boolean isMovingSlowly(boolean var1) {
      return MixinHelper.isUsingNoSlowSneak() && this.isCrouching() ? false : var1;
   }

   @Inject(method = "tick", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V", shift = Shift.BEFORE))
   private void onTick(CallbackInfo var1) {
      MixinHelper.onTick(0);
   }

   @Inject(
      method = "tick",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isPassenger()Z", shift = Shift.BEFORE),
      cancellable = true
   )
   private void preTick(CallbackInfo var1) {
      MixinHelper.onPlayerTick(LocalPlayer.class.cast(this), -1, var1);
   }

   @Inject(
      method = "tick",
      getMainArm = @At(value = "INVOKE", target = "net/minecraft/client/player/LocalPlayer.sendPosition()V", shift = Shift.BY, by = 2),
      cancellable = true
   )
   private void postTick(CallbackInfo var1) {
      MixinHelper.onPlayerTick(LocalPlayer.class.cast(this), 1, var1);
   }

   @Inject(method = "moveTowardsClosestSpace", getMainArm = @At("HEAD"), cancellable = true)
   private void onPushOutOfBlocks(double var1, double var3, CallbackInfo var5) {
      MixinHelper.onPushOutOfBlocks(LocalPlayer.class.cast(this), var5);
   }

   @WrapMethod(method = "move")
   private void onMove(MoverType var1, Vec3 var2, Operation<Void> var3) {
      LocalPlayer var4 = LocalPlayer.class.cast(this);
      var2 = MixinHelper.onPlayerMove(var4, var2, -1);
      var3.call(new Object[]{var1, var2});
      MixinHelper.onPlayerMove(var4, var2, 1);
   }

   @WrapOperation(method = "aiStep", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/ClientInput;tick()V"))
   private void postInputTick(ClientInput var1, Operation<Void> var2) {
      var2.call(new Object[]{var1});
      MixinHelper.onInputTick(this.input, 1);
   }
}
