/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1293
 *  net.minecraft.class_332
 *  net.minecraft.class_485
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import java.util.Collection;
import net.minecraft.class_1293;
import net.minecraft.class_332;
import net.minecraft.class_485;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_485.class})
public class MixinEffectRenderingInventoryScreen {
    @Inject(method={"renderEffects"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderInventoryEffects(class_332 class_3322, Collection<class_1293> collection, int n, int n2, int n3, int n4, int n5, CallbackInfo callbackInfo) {
        MixinHelper.onRenderOverlay(callbackInfo, 8);
    }
}

