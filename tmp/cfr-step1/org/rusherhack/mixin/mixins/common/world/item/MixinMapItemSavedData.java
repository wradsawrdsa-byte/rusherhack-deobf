/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_20
 *  net.minecraft.class_22
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.class_20;
import net.minecraft.class_22;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_22.class})
public class MixinMapItemSavedData {
    @Inject(method={"getDecorations"}, at={@At(value="HEAD")}, cancellable=true)
    private void getMapDecorations(CallbackInfoReturnable<Iterable<class_20>> callbackInfoReturnable) {
        MixinHelper.getMapDecorations(callbackInfoReturnable);
    }
}

