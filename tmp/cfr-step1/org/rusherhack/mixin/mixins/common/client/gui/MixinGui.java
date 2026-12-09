/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_2960
 *  net.minecraft.class_327
 *  net.minecraft.class_329
 *  net.minecraft.class_332
 *  net.minecraft.class_338
 *  net.minecraft.class_340
 *  net.minecraft.class_9779
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.client.gui;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_340;
import net.minecraft.class_9779;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_329.class})
public class MixinGui {
    @Shadow
    @Final
    private class_340 field_2026;

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Gui;renderBossOverlay(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V", shift=At.Shift.BEFORE)})
    private void onRenderHud(class_332 class_3322, class_9779 class_97792, CallbackInfo callbackInfo) {
        MixinHelper.onRender2D(class_3322, class_97792.method_60637(false), 0);
    }

    @Inject(method={"renderTextureOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderTextureOverlay(class_332 class_3322, class_2960 class_29602, float f, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 0);
    }

    @Inject(method={"renderPortalOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderPortalOverlay(class_332 class_3322, float f, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 1);
    }

    @Inject(method={"renderEffects"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderPotionEffects(class_332 class_3322, class_9779 class_97792, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 3);
    }

    @Inject(method={"displayScoreboardSidebar"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderScoreboardSidebar(CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 4);
    }

    @Inject(method={"renderCrosshair"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderCrosshair(CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 5);
    }

    @Inject(method={"renderSlot"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;getPopTime()I", shift=At.Shift.BEFORE)}, cancellable=true)
    private void onRenderHotbarSlotItemPre(class_332 class_3322, int n, int n2, class_9779 class_97792, class_1657 class_16572, class_1799 class_17992, int n3, CallbackInfo callbackInfo) {
        MixinHelper.onRenderHotbarItem(class_3322, n, n2, class_97792.method_60636(), class_17992, callbackInfo, -1);
    }

    @Inject(method={"renderSlot"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/GuiGraphics;renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V", shift=At.Shift.AFTER)}, cancellable=true)
    private void onRenderHotbarSlotItemPost(class_332 class_3322, int n, int n2, class_9779 class_97792, class_1657 class_16572, class_1799 class_17992, int n3, CallbackInfo callbackInfo) {
        MixinHelper.onRenderHotbarItem(class_3322, n, n2, class_97792.method_60636(), class_17992, callbackInfo, 1);
    }

    @WrapOperation(method={"renderChat"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/ChatComponent;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V")})
    private void onRenderChat(class_338 class_3382, class_332 class_3322, class_327 class_3272, int n, int n2, int n3, boolean bl, boolean bl2, Operation<Void> operation) {
        operation.call(new Object[]{class_3382, class_3322, MixinHelper.getChatFont(class_3272), n, n2, n3, bl, bl2});
    }
}

