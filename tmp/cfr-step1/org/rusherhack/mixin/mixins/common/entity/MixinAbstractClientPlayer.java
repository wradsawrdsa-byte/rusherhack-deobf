/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_640
 *  net.minecraft.class_742
 *  net.minecraft.class_8685
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_742.class})
public abstract class MixinAbstractClientPlayer {
    @Shadow
    @Nullable
    public abstract class_640 method_3123();

    @Inject(method={"getSkin"}, at={@At(value="RETURN")}, cancellable=true)
    private void getPlayerSkin(CallbackInfoReturnable<class_8685> callbackInfoReturnable) {
        MixinHelper.getPlayerSkin(callbackInfoReturnable, (class_742)class_742.class.cast(this), this.method_3123());
    }
}

