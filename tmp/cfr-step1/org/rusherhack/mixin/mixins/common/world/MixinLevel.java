/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1937
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1937.class})
public class MixinLevel {
    @Inject(method={"getRainLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void getRainLevel(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getWeatherLevel(callbackInfoReturnable, 0);
    }

    @Inject(method={"getThunderLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void getThunderLevel(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getWeatherLevel(callbackInfoReturnable, 1);
    }

    @Inject(method={"setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z"}, at={@At(value="HEAD")}, cancellable=true)
    private void preBlockChange(class_2338 class_23382, class_2680 class_26802, int n, int n2, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onBlockChange(class_23382, class_26802, n, callbackInfoReturnable, -1);
    }

    @Inject(method={"setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z"}, at={@At(value="RETURN")}, cancellable=true)
    private void postBlockChange(class_2338 class_23382, class_2680 class_26802, int n, int n2, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.onBlockChange(class_23382, class_26802, n, callbackInfoReturnable, 1);
    }
}

