/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  net.minecraft.class_342
 *  net.minecraft.class_408
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_408;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_408.class})
public class MixinChatScreen {
    @Shadow
    public class_342 field_2382;

    @Inject(method={"onEdited"}, at={@At(value="RETURN")})
    private void postChatEdited(String string, CallbackInfo callbackInfo) {
        MixinHelper.postChatEdited(this.field_2382);
    }

    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderChatInputHead(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if (MixinHelper.onRenderChatInput(class_3322, -1, this.field_2382)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", shift=At.Shift.BEFORE)}, cancellable=true)
    private void renderChatInput(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if (MixinHelper.onRenderChatInput(class_3322, 0, this.field_2382)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"render"}, at={@At(value="RETURN")}, cancellable=true)
    private void renderChatInputPost(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if (MixinHelper.onRenderChatInput(class_3322, 1, this.field_2382)) {
            callbackInfo.cancel();
        }
    }
}

