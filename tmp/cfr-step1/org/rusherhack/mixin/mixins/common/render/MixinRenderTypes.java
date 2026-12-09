/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_12249
 *  net.minecraft.class_1921
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_12249;
import net.minecraft.class_1921;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_12249.class})
public class MixinRenderTypes {
    @Inject(method={"armorEntityGlint"}, at={@At(value="HEAD")}, cancellable=true)
    private static void armorEntityGlint(CallbackInfoReturnable<class_1921> callbackInfoReturnable) {
        if (MixinHelper.shouldUseStrongGlint()) {
            callbackInfoReturnable.setReturnValue((Object)class_12249.method_75997());
        }
    }
}

