/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  net.minecraft.class_1657
 *  net.minecraft.class_241
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1657;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1657.class})
public abstract class MixinPlayer {
    @Inject(method={"blockInteractionRange"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockInteractionRange(CallbackInfoReturnable<Double> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue((Object)MixinHelper.getBlockReach((Double)callbackInfoReturnable.getReturnValue()));
    }

    @Inject(method={"entityInteractionRange"}, at={@At(value="RETURN")}, cancellable=true)
    private void getEntityInteractionRange(CallbackInfoReturnable<Double> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue((Object)MixinHelper.getEntityReach((Double)callbackInfoReturnable.getReturnValue()));
    }

    @WrapMethod(method={"travel"})
    private void travel(class_243 class_2432, Operation<Void> operation) {
        class_1657 class_16572 = (class_1657)class_1657.class.cast(this);
        if (!class_16572.equals((Object)class_310.method_1551().field_1724)) {
            operation.call(new Object[]{class_2432});
            return;
        }
        class_241 class_2412 = class_16572.method_5802();
        class_241 class_2413 = MixinHelper.onPlayerTravel(class_2412, false, -1);
        class_16572.method_36457(class_2413.field_1343);
        class_16572.method_36456(class_2413.field_1342);
        operation.call(new Object[]{class_2432});
        MixinHelper.onPlayerTravel(class_2413, false, 1);
        class_16572.method_36457(class_2412.field_1343);
        class_16572.method_36456(class_2412.field_1342);
    }

    @Inject(method={"isSecondaryUseActive"}, at={@At(value="RETURN")}, cancellable=true)
    private void isSecondaryUseActive(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.forcePlaceHook((class_1657)class_1657.class.cast(this), callbackInfoReturnable);
    }

    @Inject(method={"isPushedByFluid"}, at={@At(value="HEAD")}, cancellable=true)
    private void isPlayerPushedByFluid(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isPlayerPushedByFluid((class_1657)class_1657.class.cast(this), callbackInfoReturnable);
    }
}

