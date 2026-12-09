/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  net.minecraft.class_11659
 *  net.minecraft.class_1306
 *  net.minecraft.class_4587
 *  net.minecraft.class_746
 *  net.minecraft.class_759
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_11659;
import net.minecraft.class_1306;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_759;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_759.class})
public class MixinItemInHandRenderer {
    @WrapMethod(method={"renderHandsWithItems"})
    private void onRenderHandsWithItems(float f, class_4587 class_45872, class_11659 class_116592, class_746 class_7462, int n, Operation<Void> operation) {
        CallbackInfo callbackInfo = new CallbackInfo("rusherhack.renderhands", true);
        class_116592 = MixinHelper.onRenderHands(f, class_45872, class_116592, class_7462, n, callbackInfo, -1);
        if (callbackInfo.isCancelled()) {
            return;
        }
        operation.call(new Object[]{Float.valueOf(f), class_45872, class_116592, class_7462, n});
        MixinHelper.onRenderHands(f, class_45872, class_116592, class_7462, n, callbackInfo, 1);
    }

    @Inject(method={"applyItemArmTransform"}, at={@At(value="RETURN")})
    private void onApplyItemTransforms(class_4587 class_45872, class_1306 class_13062, float f, CallbackInfo callbackInfo) {
        MixinHelper.onApplyItemTransforms(class_45872, class_13062, false, callbackInfo);
    }

    @Inject(method={"renderPlayerArm"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;getPlayerRenderer(Lnet/minecraft/client/player/AbstractClientPlayer;)Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;", shift=At.Shift.BEFORE)})
    private void onApplyArmTransforms(class_4587 class_45872, class_11659 class_116592, int n, float f, float f2, class_1306 class_13062, CallbackInfo callbackInfo) {
        MixinHelper.onApplyItemTransforms(class_45872, class_13062, true, callbackInfo);
    }
}

