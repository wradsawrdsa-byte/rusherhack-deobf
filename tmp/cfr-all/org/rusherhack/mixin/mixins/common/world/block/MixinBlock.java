/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2248
 *  net.minecraft.class_2350
 *  net.minecraft.class_2680
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_2248.class})
public class MixinBlock {
    @Inject(method={"shouldRenderFace"}, at={@At(value="HEAD")}, cancellable=true)
    private static void shouldRenderFace(class_2680 class_26802, class_2680 class_26803, class_2350 class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.shouldRenderBlockFace(class_26802, callbackInfoReturnable);
    }

    @Inject(method={"getFriction"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockFriction(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getBlockFriction((class_2248)class_2248.class.cast(this), callbackInfoReturnable);
    }

    @Inject(method={"getSpeedFactor"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockSpeedFactor(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getBlockSpeedFactor((class_2248)class_2248.class.cast(this), callbackInfoReturnable);
    }
}

