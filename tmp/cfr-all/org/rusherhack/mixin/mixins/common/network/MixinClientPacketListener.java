/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.class_11749
 *  net.minecraft.class_2394
 *  net.minecraft.class_243
 *  net.minecraft.class_2749
 *  net.minecraft.class_6012
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.network;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_11749;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_2749;
import net.minecraft.class_6012;
import net.minecraft.class_634;
import net.minecraft.class_638;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_634.class})
public class MixinClientPacketListener {
    @Inject(method={"sendChat"}, at={@At(value="HEAD")}, cancellable=true)
    private void sendChat(String string, CallbackInfo callbackInfo) {
        MixinHelper.sendChatMessage(string, callbackInfo, (class_634)class_634.class.cast(this));
    }

    @Inject(method={"sendCommand"}, at={@At(value="HEAD")}, cancellable=true)
    private void sendCommand(String string, CallbackInfo callbackInfo) {
        MixinHelper.sendChatCommand(string, callbackInfo, (class_634)class_634.class.cast(this));
    }

    @Inject(method={"close"}, at={@At(value="HEAD")})
    private void onDisconnect(CallbackInfo callbackInfo) {
        MixinHelper.onDisconnect(1, callbackInfo);
    }

    @Inject(method={"handleSetHealth"}, at={@At(value="RETURN")})
    private void handleSetHealth(class_2749 class_27492, CallbackInfo callbackInfo) {
        MixinHelper.onHealthUpdate(class_27492.method_11833());
    }

    @WrapOperation(method={"handleExplosion"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientLevel;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V")})
    private void addExplosionParticle(class_638 class_6382, class_2394 class_23942, double d2, double d3, double d4, double d5, double d6, double d7, Operation<Void> operation) {
        if (MixinHelper.shouldAddExplosionEffect()) {
            operation.call(new Object[]{class_6382, class_23942, d2, d3, d4, d5, d6, d7});
        }
    }

    @WrapOperation(method={"handleExplosion"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientLevel;trackExplosionEffects(Lnet/minecraft/world/phys/Vec3;FILnet/minecraft/util/random/WeightedList;)V")})
    private void trackExplosionEffect(class_638 class_6382, class_243 class_2432, float f, int n, class_6012<class_11749> class_60122, Operation<Void> operation) {
        if (MixinHelper.shouldAddExplosionEffect()) {
            operation.call(new Object[]{class_6382, class_2432, Float.valueOf(f), n, class_60122});
        }
    }
}

