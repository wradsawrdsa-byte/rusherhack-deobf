/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2596
 *  net.minecraft.class_2598
 *  net.minecraft.class_2602
 *  net.minecraft.class_2792
 *  net.minecraft.class_9094
 *  net.minecraft.class_9145
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.network;

import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_2602;
import net.minecraft.class_2792;
import net.minecraft.class_9094;
import net.minecraft.class_9145;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_9094.class})
public class MixinGamePacketTypes {
    @Inject(method={"createClientbound"}, at={@At(value="RETURN")})
    private static <T extends class_2596<class_2602>> void createClientbound(String string, CallbackInfoReturnable<class_9145<T>> callbackInfoReturnable) {
        class_9145 class_91452 = (class_9145)callbackInfoReturnable.getReturnValue();
        MixinHelper.onRegisterPacket(class_2598.field_11942, class_91452);
    }

    @Inject(method={"createServerbound"}, at={@At(value="RETURN")})
    private static <T extends class_2596<class_2792>> void createServerbound(String string, CallbackInfoReturnable<class_9145<T>> callbackInfoReturnable) {
        class_9145 class_91452 = (class_9145)callbackInfoReturnable.getReturnValue();
        MixinHelper.onRegisterPacket(class_2598.field_11941, class_91452);
    }
}

