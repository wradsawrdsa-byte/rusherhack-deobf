/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_309
 *  net.minecraft.class_310
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_309.class})
public class MixinKeyboardHandler {
    @Shadow
    @Final
    private class_310 field_1678;

    @Inject(method={"keyPress"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;screen:Lnet/minecraft/client/gui/screens/Screen;", ordinal=0, shift=At.Shift.BEFORE)}, cancellable=true)
    private void preKeyPress(long l, int n, class_11908 class_119082, CallbackInfo callbackInfo) {
        MixinHelper.onKeyPress(l, class_119082.comp_4795(), class_119082.comp_4796(), n, class_119082.comp_4797(), callbackInfo, -1);
    }

    @Inject(method={"keyPress"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/platform/InputConstants;getKey(Lnet/minecraft/client/input/KeyEvent;)Lcom/mojang/blaze3d/platform/InputConstants$Key;", shift=At.Shift.BEFORE, ordinal=1)}, cancellable=true)
    private void onKeyPressInGame(long l, int n, class_11908 class_119082, CallbackInfo callbackInfo) {
        if (this.field_1678.field_1755 == null) {
            MixinHelper.onKeyPress(l, class_119082.comp_4795(), class_119082.comp_4796(), n, class_119082.comp_4797(), callbackInfo, 0);
        }
    }

    @Inject(method={"keyPress"}, at={@At(value="RETURN")})
    private void postKeyPress(long l, int n, class_11908 class_119082, CallbackInfo callbackInfo) {
        MixinHelper.onKeyPress(l, class_119082.comp_4795(), class_119082.comp_4796(), n, class_119082.comp_4797(), callbackInfo, 1);
    }
}

