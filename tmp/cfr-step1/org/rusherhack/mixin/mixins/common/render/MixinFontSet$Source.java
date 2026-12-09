/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11768
 *  net.minecraft.class_377$class_11641
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_11768;
import net.minecraft.class_377;
import org.rusherhack.mixin.util.ControlCharacterGlyph;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_377.class_11641.class})
public class MixinFontSet$Source {
    @Inject(method={"getGlyph"}, at={@At(value="HEAD")}, cancellable=true)
    private void getCharacterGlyph(int n, CallbackInfoReturnable<class_11768> callbackInfoReturnable) {
        if (n == 9 || n == 13) {
            callbackInfoReturnable.setReturnValue((Object)ControlCharacterGlyph.INSTANCE);
        }
    }
}

