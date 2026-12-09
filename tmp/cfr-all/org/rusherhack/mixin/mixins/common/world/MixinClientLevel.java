/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  net.minecraft.class_11743
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_5529
 *  net.minecraft.class_638
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package org.rusherhack.mixin.mixins.common.world;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.class_11743;
import net.minecraft.class_1297;
import net.minecraft.class_638;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={class_638.class})
public class MixinClientLevel {
    @Inject(method={"disconnect"}, at={@At(value="HEAD")})
    private void onDisconnect(CallbackInfo callbackInfo) {
        MixinHelper.onDisconnect(1, callbackInfo);
    }

    @Inject(method={"addEntity"}, at={@At(value="HEAD")}, cancellable=true)
    private void preAddEntity(class_1297 class_12972, CallbackInfo callbackInfo) {
        MixinHelper.onEntityAdd(class_12972.method_5628(), class_12972, callbackInfo, -1);
    }

    @Inject(method={"addEntity"}, at={@At(value="RETURN")}, cancellable=true)
    private void postAddEntity(class_1297 class_12972, CallbackInfo callbackInfo) {
        MixinHelper.onEntityAdd(class_12972.method_5628(), class_12972, callbackInfo, 1);
    }

    @Inject(method={"removeEntity"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;setRemoved(Lnet/minecraft/world/entity/Entity$RemovalReason;)V", shift=At.Shift.BEFORE)}, cancellable=true, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void preRemoveEntity(int n, class_1297.class_5529 class_55292, CallbackInfo callbackInfo, class_1297 class_12972) {
        MixinHelper.onEntityRemove(class_12972, class_55292, callbackInfo, -1);
    }

    @Inject(method={"removeEntity"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;onClientRemoval()V", shift=At.Shift.AFTER)}, cancellable=true, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void postRemoveEntity(int n, class_1297.class_5529 class_55292, CallbackInfo callbackInfo, class_1297 class_12972) {
        MixinHelper.onEntityRemove(class_12972, class_55292, callbackInfo, 1);
    }

    @ModifyReturnValue(method={"endFlashState"}, at={@At(value="RETURN")})
    private class_11743 getEndFlash(class_11743 class_117432) {
        return MixinHelper.getEndFlashState(class_117432);
    }

    @ModifyExpressionValue(method={"tick"}, at={@At(value="FIELD", target="Lnet/minecraft/client/multiplayer/ClientLevel;endFlashState:Lnet/minecraft/client/renderer/EndFlashState;", opcode=180)})
    private class_11743 tickEndFlash(class_11743 class_117432) {
        return MixinHelper.getEndFlashState(class_117432);
    }
}

