/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  net.minecraft.class_11908
 *  net.minecraft.class_1735
 *  net.minecraft.class_332
 *  net.minecraft.class_465
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_11908;
import net.minecraft.class_1735;
import net.minecraft.class_332;
import net.minecraft.class_465;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_465.class})
public class MixinAbstractContainerScreen {
    @Inject(method={"keyPressed"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;onClose()V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void onContainerClose(class_11908 class_119082, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onContainerClose(callbackInfoReturnable);
    }

    @WrapMethod(method={"renderSlot"})
    private void onRenderSlot(class_332 class_3322, class_1735 class_17352, int n, int n2, Operation<Void> operation) {
        CallbackInfo callbackInfo = new CallbackInfo("rusherhack_onRenderSlot", true);
        MixinHelper.onRenderItemSlot(class_3322, class_17352, -1, callbackInfo);
        if (callbackInfo.isCancelled()) {
            return;
        }
        operation.call(new Object[]{class_3322, class_17352, n, n2});
        MixinHelper.onRenderItemSlot(class_3322, class_17352, 1, callbackInfo);
    }
}

