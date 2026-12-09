/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_12197
 *  net.minecraft.class_12202
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.class_12197;
import net.minecraft.class_12202;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_12202.class})
public class MixinEnvironmentAttributeProbe {
    @Inject(method={"getValue"}, at={@At(value="RETURN")}, cancellable=true)
    private <Value> void getValue(class_12197<Value> class_121972, float f, CallbackInfoReturnable<Value> callbackInfoReturnable) {
        MixinHelper.getEnvironmentAttribute(class_121972, callbackInfoReturnable);
    }
}

