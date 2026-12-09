/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_744
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.class_744;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_744.class})
public class MixinClientInput {
    @Inject(method={"hasForwardImpulse"}, at={@At(value="HEAD")}, cancellable=true)
    private void hasForwardImpulse(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.playerHasForwardImpulse(callbackInfoReturnable);
    }
}

