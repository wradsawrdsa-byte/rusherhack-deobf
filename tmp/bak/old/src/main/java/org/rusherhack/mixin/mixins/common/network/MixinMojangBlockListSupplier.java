/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.patchy.MojangBlockListSupplier
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.network;

import com.mojang.patchy.MojangBlockListSupplier;
import java.util.function.Predicate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={MojangBlockListSupplier.class})
public class MixinMojangBlockListSupplier {
    @Inject(method={"createBlockList"}, at={@At(value="HEAD")}, cancellable=true)
    private void onCreateBlockList(CallbackInfoReturnable<Predicate<String>> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue(null);
    }
}

