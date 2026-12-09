/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1313
 *  net.minecraft.class_2248
 *  net.minecraft.class_243
 *  net.minecraft.class_4050
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1313;
import net.minecraft.class_2248;
import net.minecraft.class_243;
import net.minecraft.class_4050;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={class_1297.class})
public abstract class MixinEntity {
    @Inject(method={"isNoGravity"}, at={@At(value="HEAD")}, cancellable=true)
    private void isNoGravity(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isNoGravity((class_1297)class_1297.class.cast(this), callbackInfoReturnable);
    }

    @Shadow
    public abstract int method_5628();

    @Inject(method={"turn"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTurn(double d2, double d3, CallbackInfo callbackInfo) {
        class_1297 class_12972 = (class_1297)class_1297.class.cast(this);
        MixinHelper.onTurn(class_12972, d2, d3, callbackInfo);
    }

    @Inject(method={"push(DDD)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPushed(double d2, double d3, double d4, CallbackInfo callbackInfo) {
        MixinHelper.onEntityPushed((class_1297)class_1297.class.cast(this), d2, d3, d4, callbackInfo);
    }

    @ModifyVariable(method={"move"}, at=@At(value="HEAD"), argsOnly=true)
    private class_243 onEntityMove(class_243 class_2432) {
        return MixinHelper.onEntityMove((class_1297)class_1297.class.cast(this), class_2432);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;collide(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;")}, locals=LocalCapture.CAPTURE_FAILHARD)
    private void preStep(class_1313 class_13132, class_243 class_2432, CallbackInfo callbackInfo) {
        MixinHelper.onEntityStep((class_1297)class_1297.class.cast(this), 0.0, -1);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;setPos(Lnet/minecraft/world/phys/Vec3;)V")})
    private void onStep(class_1313 class_13132, class_243 class_2432, CallbackInfo callbackInfo, @Local(ordinal=1) class_243 class_2433) {
        MixinHelper.onEntityStep((class_1297)class_1297.class.cast(this), class_2433.field_1351, 0);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/util/profiling/ProfilerFiller;pop()V", ordinal=0)}, locals=LocalCapture.CAPTURE_FAILHARD)
    private void postStep(class_1313 class_13132, class_243 class_2432, CallbackInfo callbackInfo) {
        MixinHelper.onEntityStep((class_1297)class_1297.class.cast(this), 0.0, 1);
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/block/Block;updateEntityMovementAfterFallOn(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;)V")})
    private void updateEntityAfterFallOn(class_1313 class_13132, class_243 class_2432, CallbackInfo callbackInfo, @Local class_2248 class_22482) {
        MixinHelper.onEntityFallOnBlock((class_1297)class_1297.class.cast(this), class_22482);
    }

    @Inject(method={"getSharedFlag"}, at={@At(value="HEAD")}, cancellable=true)
    private void isFallFlying(int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (n == 7) {
            MixinHelper.isElytraFlying((class_1309)class_1309.class.cast(this), callbackInfoReturnable, -1);
        }
    }

    @Inject(method={"getPose"}, at={@At(value="RETURN")}, cancellable=true)
    private void getEntityPose(CallbackInfoReturnable<class_4050> callbackInfoReturnable) {
        if (((class_4050)callbackInfoReturnable.getReturnValue()).equals((Object)class_4050.field_18077)) {
            CallbackInfoReturnable callbackInfoReturnable2 = new CallbackInfoReturnable("dummy", true);
            MixinHelper.isElytraFlying((class_1309)class_1309.class.cast(this), (CallbackInfoReturnable<Boolean>)callbackInfoReturnable2, -1);
            if (callbackInfoReturnable2.getReturnValue() != null && !((Boolean)callbackInfoReturnable2.getReturnValue()).booleanValue()) {
                callbackInfoReturnable.setReturnValue((Object)class_4050.field_18076);
            }
        }
    }

    @Inject(method={"hasPose"}, at={@At(value="RETURN")}, cancellable=true)
    private void hasElytraFlyPose(class_4050 class_40502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (class_40502 == class_4050.field_18077) {
            MixinHelper.isElytraFlying((class_1309)class_1309.class.cast(this), callbackInfoReturnable, -1);
        }
    }
}

