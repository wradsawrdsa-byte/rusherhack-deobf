/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1308
 *  net.minecraft.class_927
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_927;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_927.class})
public class MixinMobRenderer {
    @Inject(method={"shouldShowName(Lnet/minecraft/world/entity/Mob;D)Z"}, at={@At(value="RETURN")}, cancellable=true)
    private void shouldShowName(class_1308 class_13082, double d2, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.shouldShowEntityNametag((class_1297)class_13082, callbackInfoReturnable);
    }
}

