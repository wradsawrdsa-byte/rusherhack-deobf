/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_304
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.class_304;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_304.class})
public class MixinKeyMapping {
    @Redirect(method={"releaseAll"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/KeyMapping;release()V"))
    private static void releaseKey(class_304 class_3042) {
        MixinHelper.onReleaseKey(class_3042);
    }

    @Inject(method={"isDown"}, at={@At(value="RETURN")}, cancellable=true)
    private void isKeyMappingDown(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isKeyMappingDown(callbackInfoReturnable, (class_304)class_304.class.cast(this));
    }
}

