/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_1838
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_3965
 *  net.minecraft.class_3966
 *  net.minecraft.class_636
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={class_636.class})
public class MixinMultiPlayerGameMode {
    @Inject(method={"performUseItemOn"}, at={@At(value="HEAD")})
    private void preInteract(class_746 class_7462, class_1268 class_12682, class_3965 class_39652, CallbackInfoReturnable<class_1269> callbackInfoReturnable) {
        MixinHelper.forcePlaceItemHook(class_7462, class_12682);
    }

    @WrapOperation(method={"performUseItemOn"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;useOn(Lnet/minecraft/world/item/context/UseOnContext;)Lnet/minecraft/world/InteractionResult;", ordinal=1)})
    private class_1269 onBlockPlacePrediction(class_1799 class_17992, class_1838 class_18382, Operation<class_1269> operation, @Local(argsOnly=true) class_3965 class_39652) {
        class_1269 class_12692 = (class_1269)operation.call(new Object[]{class_17992, class_18382});
        MixinHelper.onBlockPlacePacket(class_18382.method_20287(), class_39652, class_12692);
        return class_12692;
    }

    @Inject(method={"destroyBlock"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/block/Block;playerWillDestroy(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/level/block/state/BlockState;", shift=At.Shift.AFTER)})
    private void onDestroyBlock(class_2338 class_23382, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onDestroyBlock(class_23382, callbackInfoReturnable);
    }

    @Inject(method={"attack"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void preAttack(class_1657 class_16572, class_1297 class_12972, CallbackInfo callbackInfo) {
        MixinHelper.onAttack(class_16572, class_12972, callbackInfo, -1);
    }

    @Inject(method={"attack"}, at={@At(value="RETURN")}, cancellable=true)
    private void postAttack(class_1657 class_16572, class_1297 class_12972, CallbackInfo callbackInfo) {
        MixinHelper.onAttack(class_16572, class_12972, callbackInfo, 1);
    }

    @Inject(method={"interact"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void preInteract(class_1657 class_16572, class_1297 class_12972, class_1268 class_12682, CallbackInfoReturnable<class_1269> callbackInfoReturnable) {
        MixinHelper.onInteract(class_16572, class_12972, null, class_12682, callbackInfoReturnable, -1);
    }

    @Inject(method={"interact"}, at={@At(value="RETURN")}, cancellable=true)
    private void postInteract(class_1657 class_16572, class_1297 class_12972, class_1268 class_12682, CallbackInfoReturnable<class_1269> callbackInfoReturnable) {
        MixinHelper.onInteract(class_16572, class_12972, null, class_12682, callbackInfoReturnable, 1);
    }

    @Inject(method={"interactAt"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void preInteractAt(class_1657 class_16572, class_1297 class_12972, class_3966 class_39662, class_1268 class_12682, CallbackInfoReturnable<class_1269> callbackInfoReturnable) {
        MixinHelper.onInteract(class_16572, class_12972, class_39662, class_12682, callbackInfoReturnable, -1);
    }

    @Inject(method={"interactAt"}, at={@At(value="RETURN")}, cancellable=true)
    private void postInteractAt(class_1657 class_16572, class_1297 class_12972, class_3966 class_39662, class_1268 class_12682, CallbackInfoReturnable<class_1269> callbackInfoReturnable) {
        MixinHelper.onInteract(class_16572, class_12972, class_39662, class_12682, callbackInfoReturnable, 1);
    }

    @Inject(method={"startDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    public void preStartDestroyBlock(class_2338 class_23382, class_2350 class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onHitBlock(class_23382, class_23502, callbackInfoReturnable, -1);
    }

    @Inject(method={"startDestroyBlock"}, at={@At(value="RETURN")})
    public void postStartDestroyBlock(class_2338 class_23382, class_2350 class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onHitBlock(class_23382, class_23502, callbackInfoReturnable, 1);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void preContinueDestroyBlock(class_2338 class_23382, class_2350 class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onDamageBlock(class_23382, class_23502, callbackInfoReturnable, -1);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/tutorial/Tutorial;onDestroyBlock(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;F)V", shift=At.Shift.BEFORE, ordinal=1)}, locals=LocalCapture.CAPTURE_FAILHARD)
    private void onContinueDestroyBlock(class_2338 class_23382, class_2350 class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onDamageBlock(class_23382, class_23502, callbackInfoReturnable, 0);
    }

    @Inject(method={"continueDestroyBlock"}, at={@At(value="RETURN")})
    private void postContinueDestroyBlock(class_2338 class_23382, class_2350 class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onDamageBlock(class_23382, class_23502, callbackInfoReturnable, 1);
    }

    @Inject(method={"stopDestroyBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onStopDestroyBlock(CallbackInfo callbackInfo) {
        MixinHelper.onStopDestroyBlock(callbackInfo);
    }

    @Inject(method={"releaseUsingItem"}, at={@At(value="HEAD")}, cancellable=true)
    public void releaseUsingItem(class_1657 class_16572, CallbackInfo callbackInfo) {
        MixinHelper.onReleaseUseItem(callbackInfo);
    }
}

