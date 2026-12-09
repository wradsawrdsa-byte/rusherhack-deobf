/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1799
 *  net.minecraft.class_241
 *  net.minecraft.class_310
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArgs
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_241;
import net.minecraft.class_310;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={class_1309.class}, priority=999)
public class MixinLivingEntity {
    @Unique
    private class_1799 rh_useItem;

    @Inject(method={"getCurrentSwingDuration"}, at={@At(value="RETURN")}, cancellable=true)
    private void getSwingSpeed(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        MixinHelper.getSwingSpeed((class_1309)class_1309.class.cast(this), callbackInfoReturnable);
    }

    @Inject(method={"completeUsingItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;", shift=At.Shift.BEFORE)})
    private void onCompleteUsingItemPre(CallbackInfo callbackInfo) {
        class_1309 class_13092 = (class_1309)class_1309.class.cast(this);
        this.rh_useItem = class_13092.method_6030();
        MixinHelper.onCompleteUsingItem(class_13092, this.rh_useItem, -1);
    }

    @Inject(method={"completeUsingItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;", shift=At.Shift.AFTER)})
    private void onCompleteUsingItemOn(CallbackInfo callbackInfo) {
        MixinHelper.onCompleteUsingItem((class_1309)class_1309.class.cast(this), this.rh_useItem, 0);
    }

    @Inject(method={"completeUsingItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;stopUsingItem()V", shift=At.Shift.AFTER)})
    private void onCompleteUsingItemPost(CallbackInfo callbackInfo) {
        MixinHelper.onCompleteUsingItem((class_1309)class_1309.class.cast(this), this.rh_useItem, 1);
    }

    @Inject(method={"isFallFlying"}, at={@At(value="RETURN")}, cancellable=true)
    private void isFallFlying(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.isElytraFlying((class_1309)class_1309.class.cast(this), callbackInfoReturnable, 0);
    }

    @WrapMethod(method={"jumpFromGround"})
    private void onJumpFromGround(Operation<Void> operation) {
        class_1309 class_13092 = (class_1309)class_1309.class.cast(this);
        if (!class_13092.equals((Object)class_310.method_1551().field_1724)) {
            operation.call(new Object[0]);
            return;
        }
        class_241 class_2412 = class_13092.method_5802();
        class_241 class_2413 = MixinHelper.onPlayerTravel(class_2412, true, -1);
        class_13092.method_36457(class_2413.field_1343);
        class_13092.method_36456(class_2413.field_1342);
        operation.call(new Object[0]);
        MixinHelper.onPlayerTravel(class_2413, true, 1);
        class_13092.method_36457(class_2412.field_1343);
        class_13092.method_36456(class_2412.field_1342);
    }

    @Inject(method={"spawnItemParticles"}, at={@At(value="HEAD")}, cancellable=true)
    private void spawnItemParticles(class_1799 class_17992, int n, CallbackInfo callbackInfo) {
        MixinHelper.spawnItemParticles(class_17992, callbackInfo);
    }

    @ModifyArgs(method={"checkAutoSpinAttack"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/phys/Vec3;scale(D)Lnet/minecraft/world/phys/Vec3;"), require=0)
    private void modifyTridentCollision(Args args) {
        MixinHelper.modifyTridentCollision(args, (class_1309)class_1309.class.cast(this));
    }

    @Inject(method={"maxUpStep"}, at={@At(value="RETURN")}, cancellable=true)
    private void onMaxUpStep(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        MixinHelper.getEntityStepHeight((class_1297)class_1309.class.cast(this), callbackInfoReturnable);
    }
}

