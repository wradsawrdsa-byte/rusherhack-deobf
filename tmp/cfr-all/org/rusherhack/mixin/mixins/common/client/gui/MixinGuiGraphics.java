/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2960
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_5684
 *  net.minecraft.class_8000
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.client.gui;

import java.util.List;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5684;
import net.minecraft.class_8000;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_332.class})
public class MixinGuiGraphics {
    @Inject(method={"renderTooltip"}, at={@At(value="HEAD")}, cancellable=true)
    private void preRenderTooltip(class_327 class_3272, List<class_5684> list, int n, int n2, class_8000 class_80002, @Nullable class_2960 class_29602, CallbackInfo callbackInfo) {
        MixinHelper.onRenderTooltip((class_332)class_332.class.cast(this), list, n, n2, class_80002, -1, callbackInfo);
    }

    @Inject(method={"renderTooltip"}, at={@At(value="TAIL")}, cancellable=true)
    private void postRenderTooltip(class_327 class_3272, List<class_5684> list, int n, int n2, class_8000 class_80002, @Nullable class_2960 class_29602, CallbackInfo callbackInfo) {
        MixinHelper.onRenderTooltip((class_332)class_332.class.cast(this), list, n, n2, class_80002, 1, callbackInfo);
    }
}

