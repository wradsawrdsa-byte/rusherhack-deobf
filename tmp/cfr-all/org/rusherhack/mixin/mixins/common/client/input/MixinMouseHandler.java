/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11910
 *  net.minecraft.class_1661
 *  net.minecraft.class_312
 *  org.joml.Vector2i
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.class_11910;
import net.minecraft.class_1661;
import net.minecraft.class_312;
import org.joml.Vector2i;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={class_312.class})
public class MixinMouseHandler {
    @Inject(method={"onButton"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/KeyMapping;set(Lcom/mojang/blaze3d/platform/InputConstants$Key;Z)V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void onMousePress(long l, class_11910 class_119102, int n, CallbackInfo callbackInfo) {
        MixinHelper.onMousePress(l, class_119102.comp_4801(), n, class_119102.comp_4797(), callbackInfo, 0);
    }

    @Inject(method={"onButton"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/Minecraft;getOverlay()Lnet/minecraft/client/gui/screens/Overlay;", shift=At.Shift.BEFORE)}, cancellable=true)
    private void onMousePress2(long l, class_11910 class_119102, int n, CallbackInfo callbackInfo) {
        MixinHelper.onMousePress(l, class_119102.comp_4801(), n, class_119102.comp_4797(), callbackInfo, -1);
    }

    @Inject(method={"onScroll"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;screen:Lnet/minecraft/client/gui/screens/Screen;", ordinal=0, shift=At.Shift.BEFORE)}, cancellable=true)
    private void onMouseScroll(long l, double d2, double d3, CallbackInfo callbackInfo) {
        MixinHelper.onMouseScroll(l, d2, d3, callbackInfo);
    }

    @Inject(method={"onScroll"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Inventory;setSelectedSlot(I)V", shift=At.Shift.BEFORE)}, cancellable=true, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void onHotbarScroll(long l, double d2, double d3, CallbackInfo callbackInfo, boolean bl, double d4, double d5, double d6, Vector2i vector2i, int n, class_1661 class_16612) {
        MixinHelper.onHotbarScroll(n, callbackInfo);
    }

    @Inject(method={"onMove"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/Minecraft;isWindowActive()Z", ordinal=0, shift=At.Shift.BEFORE)}, cancellable=true)
    private void onMouseMove(long l, double d2, double d3, CallbackInfo callbackInfo) {
        MixinHelper.onMouseMove(l, d2, d3, callbackInfo);
    }
}

