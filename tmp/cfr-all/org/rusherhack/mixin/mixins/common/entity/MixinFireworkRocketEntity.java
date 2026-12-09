/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.class_1309
 *  net.minecraft.class_1671
 *  net.minecraft.class_241
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1309;
import net.minecraft.class_1671;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={class_1671.class})
public class MixinFireworkRocketEntity {
    @WrapOperation(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;isFallFlying()Z")})
    private boolean isFallFlying(class_1309 class_13092, Operation<Boolean> operation) {
        if (class_13092.equals((Object)class_310.method_1551().field_1724) && MixinHelper.stopFireworkBoost()) {
            return false;
        }
        return (Boolean)operation.call(new Object[]{class_13092});
    }

    @WrapOperation(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;")})
    private class_243 getPlayerLookAngle(class_1309 class_13092, Operation<class_243> operation) {
        if (!class_13092.equals((Object)class_310.method_1551().field_1724)) {
            return (class_243)operation.call(new Object[]{class_13092});
        }
        class_241 class_2412 = class_13092.method_5802();
        class_241 class_2413 = MixinHelper.onPlayerTravel(class_2412, false, -1);
        class_13092.method_36457(class_2413.field_1343);
        class_13092.method_36456(class_2413.field_1342);
        class_243 class_2432 = (class_243)operation.call(new Object[]{class_13092});
        MixinHelper.onPlayerTravel(class_2413, false, 1);
        class_13092.method_36457(class_2412.field_1343);
        class_13092.method_36456(class_2412.field_1342);
        return class_2432;
    }
}

