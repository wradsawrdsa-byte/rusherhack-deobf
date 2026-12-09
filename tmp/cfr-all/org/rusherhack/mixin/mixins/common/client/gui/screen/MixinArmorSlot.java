/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.class_1657;
import net.minecraft.class_1799;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets={"net.minecraft.world.inventory.ArmorSlot"})
public class MixinArmorSlot {
    @Inject(method={"getMaxStackSize"}, at={@At(value="HEAD")}, cancellable=true)
    public void getMaxStackSize(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        MixinHelper.getMaxInventoryArmorSlotStackSize(callbackInfoReturnable);
    }

    @Inject(method={"mayPlace"}, at={@At(value="HEAD")}, cancellable=true)
    public void mayPlace(class_1799 class_17992, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.mayInteractWithInventoryArmorSlot(callbackInfoReturnable);
    }

    @Inject(method={"mayPickup"}, at={@At(value="HEAD")}, cancellable=true)
    public void mayPickup(class_1657 class_16572, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.mayInteractWithInventoryArmorSlot(callbackInfoReturnable);
    }
}

