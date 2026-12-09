/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1058
 *  net.minecraft.class_11659
 *  net.minecraft.class_310
 *  net.minecraft.class_4587
 *  net.minecraft.class_4597
 *  net.minecraft.class_4603
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4603;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_4603.class})
public class MixinScreenEffectRenderer {
    @Inject(method={"renderItemActivationAnimation"}, at={@At(value="HEAD")}, cancellable=true)
    private void preRenderItemActivationAnimation(class_4587 class_45872, float f, class_11659 class_116592, CallbackInfo callbackInfo) {
        MixinHelper.onRenderEffect(callbackInfo, 0);
    }

    @Inject(method={"renderTex"}, at={@At(value="HEAD")}, cancellable=true)
    private static void preRenderTex(class_1058 class_10582, class_4587 class_45872, class_4597 class_45972, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 2);
    }

    @Inject(method={"renderWater"}, at={@At(value="HEAD")}, cancellable=true)
    private static void preRenderWater(class_310 class_3102, class_4587 class_45872, class_4597 class_45972, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 2);
    }

    @Inject(method={"renderFire"}, at={@At(value="HEAD")}, cancellable=true)
    private static void preRenderFire(class_4587 class_45872, class_4597 class_45972, class_1058 class_10582, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 2);
    }
}

