/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10255
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.class_10255;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_10255.class})
public class MixinAbstractBoat {
    @Inject(method={"setInput"}, at={@At(value="HEAD")}, cancellable=true)
    private void setInput(boolean bl, boolean bl2, boolean bl3, boolean bl4, CallbackInfo callbackInfo) {
        MixinHelper.setBoatInput((class_10255)class_10255.class.cast(this), bl3, bl4, callbackInfo);
    }
}

