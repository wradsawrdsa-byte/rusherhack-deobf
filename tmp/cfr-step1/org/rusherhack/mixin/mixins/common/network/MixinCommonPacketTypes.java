/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2596
 *  net.minecraft.class_2598
 *  net.minecraft.class_8705
 *  net.minecraft.class_8706
 *  net.minecraft.class_9145
 *  net.minecraft.class_9152
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.network;

import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_8705;
import net.minecraft.class_8706;
import net.minecraft.class_9145;
import net.minecraft.class_9152;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_9152.class})
public class MixinCommonPacketTypes {
    @Inject(method={"createClientbound"}, at={@At(value="RETURN")})
    private static <T extends class_2596<class_8705>> void createClientbound(String string, CallbackInfoReturnable<class_9145<T>> callbackInfoReturnable) {
        class_9145 class_91452 = (class_9145)callbackInfoReturnable.getReturnValue();
        MixinHelper.onRegisterPacket(class_2598.field_11942, class_91452);
    }

    @Inject(method={"createServerbound"}, at={@At(value="RETURN")})
    private static <T extends class_2596<class_8706>> void createServerbound(String string, CallbackInfoReturnable<class_9145<T>> callbackInfoReturnable) {
        class_9145 class_91452 = (class_9145)callbackInfoReturnable.getReturnValue();
        MixinHelper.onRegisterPacket(class_2598.field_11941, class_91452);
    }
}

