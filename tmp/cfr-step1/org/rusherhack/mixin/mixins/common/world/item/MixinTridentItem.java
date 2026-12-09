/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_1835
 *  net.minecraft.class_1937
 *  net.minecraft.class_310
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1835;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1835.class})
public class MixinTridentItem {
    @Unique
    private boolean rusherhack$oldInWater;

    @Inject(method={"use"}, at={@At(value="HEAD")})
    private void preUseTrident(class_1937 class_19372, class_1657 class_16572, class_1268 class_12682, CallbackInfoReturnable<class_1269> callbackInfoReturnable) {
        if (class_16572 != class_310.method_1551().field_1724) {
            return;
        }
        this.rusherhack$oldInWater = class_16572.method_5799();
        if (MixinHelper.shouldTridentBoost()) {
            IMixinEntity iMixinEntity = (IMixinEntity)class_16572;
            iMixinEntity.setTouchingWater(true);
        }
    }

    @Inject(method={"use"}, at={@At(value="RETURN")})
    private void postUseTrident(class_1937 class_19372, class_1657 class_16572, class_1268 class_12682, CallbackInfoReturnable<class_1269> callbackInfoReturnable) {
        if (class_16572 != class_310.method_1551().field_1724) {
            return;
        }
        IMixinEntity iMixinEntity = (IMixinEntity)class_16572;
        iMixinEntity.setTouchingWater(this.rusherhack$oldInWater);
    }

    @Inject(method={"releaseUsing"}, at={@At(value="HEAD")})
    private void preReleaseUsingTrident(class_1799 class_17992, class_1937 class_19372, class_1309 class_13092, int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (class_13092 != class_310.method_1551().field_1724) {
            return;
        }
        this.rusherhack$oldInWater = class_13092.method_5799();
        if (MixinHelper.shouldTridentBoost()) {
            IMixinEntity iMixinEntity = (IMixinEntity)class_13092;
            iMixinEntity.setTouchingWater(true);
        }
    }

    @Inject(method={"releaseUsing"}, at={@At(value="RETURN")})
    private void postReleaseUsingTrident(class_1799 class_17992, class_1937 class_19372, class_1309 class_13092, int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (class_13092 != class_310.method_1551().field_1724) {
            return;
        }
        IMixinEntity iMixinEntity = (IMixinEntity)class_13092;
        iMixinEntity.setTouchingWater(this.rusherhack$oldInWater);
    }

    @ModifyVariable(method={"releaseUsing"}, at=@At(value="HEAD"), ordinal=0, argsOnly=true)
    private int modifyTimeCharged(int n) {
        if (MixinHelper.shouldInstantTrident()) {
            return 0;
        }
        return n;
    }
}

