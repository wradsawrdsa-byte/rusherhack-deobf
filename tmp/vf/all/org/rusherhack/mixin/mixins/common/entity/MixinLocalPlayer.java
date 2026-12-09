package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1313;
import net.minecraft.class_243;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_746.class},
   priority = 999
)
public abstract class MixinLocalPlayer {
   @Shadow
   public class_744 field_3913;

   @Shadow
   public abstract boolean method_18276();

   @ModifyExpressionValue(
      method = {"handlePortalTransitionEffect"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;isAllowedInPortal()Z"
      )},
      require = 0
   )
   private boolean isPauseScreen(boolean var1) {
      return MixinHelper.isUsingPortalGui() ? true : var1;
   }

   @Inject(
      method = {"isControlledCamera"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void isPlayerControllingCamera(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isPlayerControllingCamera(class_746.class.cast(this), var1);
   }

   @ModifyExpressionValue(
      method = {"canStartSprinting"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isFallFlying()Z"
      )}
   )
   private boolean canStartSprintingElytraFlyingCheck(boolean var1) {
      return MixinHelper.canStartSprintingWhileElytraFlying(false) ? false : var1;
   }

   @ModifyExpressionValue(
      method = {"canStartSprinting"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isSlowDueToUsingItem()Z"
      )}
   )
   private boolean shouldStopSprintingElytraFlyingCheck2(boolean var1) {
      return MixinHelper.canStartSprintingWhileElytraFlying(false) ? false : var1;
   }

   @Inject(
      method = {"isUsingItem"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void isUsingItem(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.multiTaskHook(0, var1);
      MixinHelper.noSlowHook(0, var1);
   }

   @Inject(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;canStartSprinting()Z",
         shift = Shift.BEFORE
      )}
   )
   private void preStartSprint(CallbackInfo var1) {
      MixinHelper.noSlowHook(-1, var1);
   }

   @Inject(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;canStartSprinting()Z",
         shift = Shift.AFTER
      )}
   )
   private void postStartSprint(CallbackInfo var1) {
      MixinHelper.noSlowHook(1, var1);
   }

   @ModifyExpressionValue(
      method = {"modifyInput"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"
      )}
   )
   private boolean isUsingItem(boolean var1) {
      return MixinHelper.isUsingNoSlowItems() ? false : var1;
   }

   @ModifyExpressionValue(
      method = {"modifyInput"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isMovingSlowly()Z"
      )}
   )
   private boolean isMovingSlowly(boolean var1) {
      return MixinHelper.isUsingNoSlowSneak() && this.method_18276() ? false : var1;
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V",
         shift = Shift.BEFORE
      )}
   )
   private void onTick(CallbackInfo var1) {
      MixinHelper.onTick(0);
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isPassenger()Z",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void preTick(CallbackInfo var1) {
      MixinHelper.onPlayerTick(class_746.class.cast(this), -1, var1);
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "net/minecraft/client/player/LocalPlayer.sendPosition()V",
         shift = Shift.BY,
         by = 2
      )},
      cancellable = true
   )
   private void postTick(CallbackInfo var1) {
      MixinHelper.onPlayerTick(class_746.class.cast(this), 1, var1);
   }

   @Inject(
      method = {"moveTowardsClosestSpace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onPushOutOfBlocks(double var1, double var3, CallbackInfo var5) {
      MixinHelper.onPushOutOfBlocks(class_746.class.cast(this), var5);
   }

   @WrapMethod(
      method = {"move"}
   )
   private void onMove(class_1313 var1, class_243 var2, Operation<Void> var3) {
      class_746 var4 = class_746.class.cast(this);
      var2 = MixinHelper.onPlayerMove(var4, var2, -1);
      var3.call(new Object[]{var1, var2});
      MixinHelper.onPlayerMove(var4, var2, 1);
   }

   @WrapOperation(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/ClientInput;tick()V"
      )}
   )
   private void postInputTick(class_744 var1, Operation<Void> var2) {
      var2.call(new Object[]{var1});
      MixinHelper.onInputTick(this.field_3913, 1);
   }
}
