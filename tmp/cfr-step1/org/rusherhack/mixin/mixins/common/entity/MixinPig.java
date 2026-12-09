/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_1452
 *  net.minecraft.class_1657
 *  net.minecraft.class_243
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.class_1309;
import net.minecraft.class_1452;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1452.class})
public class MixinPig {
    @Inject(method={"getControllingPassenger"}, at={@At(value="HEAD")}, cancellable=true)
    public void getControllingPassenger(CallbackInfoReturnable<class_1309> callbackInfoReturnable) {
        MixinHelper.getPigPassenger((class_1452)class_1452.class.cast(this), callbackInfoReturnable);
    }

    @Inject(method={"getRiddenInput"}, at={@At(value="HEAD")}, cancellable=true)
    public void getRiddenInput(class_1657 class_16572, class_243 class_2432, CallbackInfoReturnable<class_243> callbackInfoReturnable) {
        MixinHelper.getPigInput((class_1452)class_1452.class.cast(this), callbackInfoReturnable);
    }
}

