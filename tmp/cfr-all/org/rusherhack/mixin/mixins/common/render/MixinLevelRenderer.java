/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4604
 *  net.minecraft.class_746
 *  net.minecraft.class_761
 *  net.minecraft.class_9779
 *  net.minecraft.class_9909
 *  net.minecraft.class_9916
 *  net.minecraft.class_9922
 *  net.minecraft.class_9925
 *  net.minecraft.class_9960
 *  org.joml.Matrix4f
 *  org.joml.Vector4f
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4604;
import net.minecraft.class_746;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9922;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_761.class})
public abstract class MixinLevelRenderer {
    @Unique
    private static final boolean DEBUG_3D = System.getProperty("rusherhack.debug.render_3d", "false").equalsIgnoreCase("true");
    @Shadow
    @Final
    private class_9960 field_53081;

    @Shadow
    public abstract void method_22979(class_4587 var1);

    @Inject(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/LevelRenderer;addLateDebugPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/renderer/state/CameraRenderState;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Matrix4f;)V", shift=At.Shift.AFTER)})
    private void postRenderLevel(class_9922 class_99222, class_9779 class_97792, boolean bl, class_4184 class_41842, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean bl2, CallbackInfo callbackInfo, @Local class_4604 class_46042, @Local class_9909 class_99092) {
        MixinHelper.updateMatrices(class_41842, matrix4f, matrix4f2, matrix4f3, class_46042);
        if (DEBUG_3D) {
            return;
        }
        class_9916 class_99162 = class_99092.method_61911("rusherhack_3d");
        class_9925 class_99252 = this.field_53081.field_53091 = class_99162.method_61933(this.field_53081.field_53091);
        class_9779 class_97793 = class_97792;
        MixinLevelRenderer mixinLevelRenderer = this;
        class_99162.method_61929(() -> {
            class_4587 class_45872 = new class_4587();
            MixinHelper.onRender3D(class_45872, class_97793.method_60637(false), 0);
            this.method_22979(class_45872);
        });
    }

    @WrapOperation(method={"extractVisibleEntities"}, constant={@Constant(classValue=class_746.class)}, require=0)
    private boolean isCameraEntityInstanceOfLocalPlayer(Object object, Operation<Boolean> operation) {
        return (Boolean)operation.call(new Object[]{MixinHelper.getCameraEntity(object)});
    }

    @ModifyExpressionValue(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;isSpectator()Z")})
    private boolean isSpectator(boolean bl) {
        return MixinHelper.isSpectator(bl);
    }
}

