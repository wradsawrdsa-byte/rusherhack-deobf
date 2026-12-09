/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_746.class}, priority=999)
public abstract class MixinLocalPlayer {
    @Shadow
    public class_744 field_3913;

    @Shadow
    public abstract boolean method_18276();

    @ModifyExpressionValue(method={"handlePortalTransitionEffect"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;isAllowedInPortal()Z")}, require=0)
    private boolean isPauseScreen(boolean bl) {
        if (MixinHelper.isUsingPortalGui()) {
            return true;
        }
        return bl;
    }

    @Inject(method={"isControlledCamera"}, at={@At(value="HEAD")}, cancellable=true)
    private void isPlayerControllingCamera(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isPlayerControllingCamera((class_746)class_746.class.cast(this), callbackInfoReturnable);
    }

    @ModifyExpressionValue(method={"canStartSprinting"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isFallFlying()Z")})
    private boolean canStartSprintingElytraFlyingCheck(boolean bl) {
        if (MixinHelper.canStartSprintingWhileElytraFlying(false)) {
            return false;
        }
        return bl;
    }

    @ModifyExpressionValue(method={"canStartSprinting"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isSlowDueToUsingItem()Z")})
    private boolean shouldStopSprintingElytraFlyingCheck2(boolean bl) {
        if (MixinHelper.canStartSprintingWhileElytraFlying(false)) {
            return false;
        }
        return bl;
    }

    @Inject(method={"isUsingItem"}, at={@At(value="RETURN")}, cancellable=true)
    private void isUsingItem(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.multiTaskHook(0, callbackInfoReturnable);
        MixinHelper.noSlowHook(0, callbackInfoReturnable);
    }

    @Inject(method={"aiStep"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;canStartSprinting()Z", shift=At.Shift.BEFORE)})
    private void preStartSprint(CallbackInfo callbackInfo) {
        MixinHelper.noSlowHook(-1, callbackInfo);
    }

    @Inject(method={"aiStep"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;canStartSprinting()Z", shift=At.Shift.AFTER)})
    private void postStartSprint(CallbackInfo callbackInfo) {
        MixinHelper.noSlowHook(1, callbackInfo);
    }

    @ModifyExpressionValue(method={"modifyInput"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z")})
    private boolean isUsingItem(boolean bl) {
        if (MixinHelper.isUsingNoSlowItems()) {
            return false;
        }
        return bl;
    }

    @ModifyExpressionValue(method={"modifyInput"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isMovingSlowly()Z")})
    private boolean isMovingSlowly(boolean bl) {
        if (MixinHelper.isUsingNoSlowSneak() && this.method_18276()) {
            return false;
        }
        return bl;
    }

    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/AbstractClientPlayer;tick()V", shift=At.Shift.BEFORE)})
    private void onTick(CallbackInfo callbackInfo) {
        MixinHelper.onTick(0);
    }

    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isPassenger()Z", shift=At.Shift.BEFORE)}, cancellable=true)
    private void preTick(CallbackInfo callbackInfo) {
        MixinHelper.onPlayerTick((class_746)class_746.class.cast(this), -1, callbackInfo);
    }

    @Inject(method={"tick"}, at={@At(value="INVOKE", target="net/minecraft/client/player/LocalPlayer.sendPosition()V", shift=At.Shift.BY, by=2)}, cancellable=true)
    private void postTick(CallbackInfo callbackInfo) {
        MixinHelper.onPlayerTick((class_746)class_746.class.cast(this), 1, callbackInfo);
    }

    @Inject(method={"moveTowardsClosestSpace"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPushOutOfBlocks(double d, double d2, CallbackInfo callbackInfo) {
        MixinHelper.onPushOutOfBlocks((class_746)class_746.class.cast(this), callbackInfo);
    }

    @WrapMethod(method={"move"})
    private void onMove(class_1313 class_13132, class_243 class_2432, Operation<Void> operation) {
        class_746 class_7462 = (class_746)class_746.class.cast(this);
        class_2432 = MixinHelper.onPlayerMove(class_7462, class_2432, -1);
        operation.call(new Object[]{class_13132, class_2432});
        MixinHelper.onPlayerMove(class_7462, class_2432, 1);
    }

    @WrapOperation(method={"aiStep"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/ClientInput;tick()V")})
    private void postInputTick(class_744 class_7442, Operation<Void> operation) {
        operation.call(new Object[]{class_7442});
        MixinHelper.onInputTick(this.field_3913, 1);
    }
}

