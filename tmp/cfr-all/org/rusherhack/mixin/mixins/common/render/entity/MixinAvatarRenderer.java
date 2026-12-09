/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10055
 *  net.minecraft.class_1007
 *  net.minecraft.class_11659
 *  net.minecraft.class_12075
 *  net.minecraft.class_243
 *  net.minecraft.class_4587
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_1007.class})
public class MixinAvatarRenderer {
    @Inject(method={"submitNameTag"}, at={@At(value="HEAD")}, cancellable=true)
    private void preSubmitNametag(class_10055 class_100552, class_4587 class_45872, class_11659 class_116592, class_12075 class_120752, CallbackInfo callbackInfo) {
        if (class_100552.field_53337 != null) {
            class_100552.field_53337 = MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), class_100552.field_53337, class_45872, class_116592, class_100552.field_61820, callbackInfo, -1);
        }
    }

    @Inject(method={"submitNameTag"}, at={@At(value="RETURN")}, cancellable=true)
    private void postSubmitNametag(class_10055 class_100552, class_4587 class_45872, class_11659 class_116592, class_12075 class_120752, CallbackInfo callbackInfo) {
        if (class_100552.field_53337 != null) {
            MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), class_100552.field_53337, class_45872, class_116592, class_100552.field_61820, callbackInfo, 1);
        }
    }

    @Redirect(method={"extractFlightData"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/phys/Vec3;horizontalDistanceSqr()D"))
    private double getSpin(class_243 class_2432) {
        if (MixinHelper.shouldCancelElytraSpin()) {
            return 0.0;
        }
        return class_2432.method_37268();
    }
}

