/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_638$class_5271
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.class_638;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_638.class_5271.class})
public class MixinClientLevelData {
    @Inject(method={"getDayTime"}, at={@At(value="RETURN")}, cancellable=true)
    private void getDayTime(CallbackInfoReturnable<Long> callbackInfoReturnable) {
        MixinHelper.getDayTime(callbackInfoReturnable);
    }
}

