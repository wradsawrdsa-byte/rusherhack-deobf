/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2350
 *  net.minecraft.class_2680
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Pseudo
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.compatibility.sodium;

import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets={"net.caffeinemc.mods.sodium.client.render.model.AbstractBlockRenderContext"}, remap=false)
public class MixinAbstractBlockRenderContext {
    @Shadow
    public class_2680 state;

    @Inject(method={"shouldDrawSide"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void shouldDrawSide(class_2350 class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.shouldRenderBlockFace(this.state, callbackInfoReturnable);
    }
}

