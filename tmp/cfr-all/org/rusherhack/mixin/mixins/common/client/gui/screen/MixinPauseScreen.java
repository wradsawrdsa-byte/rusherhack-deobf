/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_433
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.class_433;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_433.class})
public class MixinPauseScreen {
    @Inject(method={"lambda$createPauseMenu$7"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDisconnect(CallbackInfo callbackInfo) {
        MixinHelper.onDisconnect(-1, callbackInfo);
    }
}

