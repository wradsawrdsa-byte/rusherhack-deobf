/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.class_1297
 *  net.minecraft.class_1937
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_757
 *  net.minecraft.class_765
 *  net.minecraft.class_9779
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_765;
import net.minecraft.class_9779;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_757.class})
public class MixinGameRenderer {
    @Shadow
    @Final
    private class_310 field_4015;
    @Shadow
    @Final
    private class_4184 field_18765;
    @Shadow
    @Final
    private class_765 field_4028;

    @Inject(method={"pick(F)V"}, at={@At(value="RETURN")})
    private void updateHitResult(float f, CallbackInfo callbackInfo) {
        MixinHelper.onUpdateHitResult(f);
    }

    @Redirect(method={"pick(F)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Minecraft;getCameraEntity()Lnet/minecraft/world/entity/Entity;"), require=0)
    private class_1297 getCameraEntity(class_310 class_3102) {
        return MixinHelper.getCameraEntityForPick(class_3102);
    }

    @Inject(method={"render"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;level:Lnet/minecraft/client/multiplayer/ClientLevel;", ordinal=3, shift=At.Shift.BEFORE)})
    private void onPreRender2D(class_9779 class_97792, boolean bl, CallbackInfo callbackInfo, @Local class_332 class_3322) {
        MixinHelper.onRender2D(class_3322, class_97792.method_60637(false), -1);
    }

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift=At.Shift.BEFORE)})
    private void onPostRender2D(class_9779 class_97792, boolean bl, CallbackInfo callbackInfo, @Local class_332 class_3322) {
        MixinHelper.onRender2D(class_3322, class_97792.method_60637(false), 1);
    }

    @WrapOperation(method={"updateCamera"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;ZZF)V")})
    private void onCameraSetup(class_4184 class_41842, class_1937 class_19372, class_1297 class_12972, boolean bl, boolean bl2, float f, Operation<Void> operation) {
        MixinHelper.onCameraSetup(this.field_18765, this.field_4015.method_1560(), -1);
        operation.call(new Object[]{class_41842, class_19372, class_12972, bl, bl2, Float.valueOf(f)});
        MixinHelper.onCameraSetup(this.field_18765, this.field_4015.method_1560(), 1);
    }

    @Inject(method={"getFov"}, at={@At(value="RETURN")}, cancellable=true)
    private void getFov(class_4184 class_41842, float f, boolean bl, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getCameraFov(class_41842, f, bl, callbackInfoReturnable);
    }

    @Inject(method={"bobHurt"}, at={@At(value="HEAD")}, cancellable=true)
    private void bobHurt(class_4587 class_45872, float f, CallbackInfo callbackInfo) {
        MixinHelper.onViewTransform(callbackInfo, 2);
    }

    @Inject(method={"bobView"}, at={@At(value="HEAD")}, cancellable=true)
    private void bobView(class_4587 class_45872, float f, CallbackInfo callbackInfo) {
        MixinHelper.onViewTransform(callbackInfo, 1);
    }

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline()V", shift=At.Shift.BEFORE)})
    private void postRender3D(class_9779 class_97792, boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.onRender3D(new class_4587(), class_97792.method_60637(false), 1);
    }

    @WrapMethod(method={"renderLevel"})
    private void onRenderLevel(class_9779 class_97792, Operation<Void> operation) {
        MixinHelper.onRenderLevel(class_97792, this.field_4028, operation);
    }
}

