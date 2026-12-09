/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10017
 *  net.minecraft.class_11659
 *  net.minecraft.class_12075
 *  net.minecraft.class_1297
 *  net.minecraft.class_4587
 *  net.minecraft.class_897
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_897;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_897.class})
public class MixinEntityRenderer<T extends class_1297, S extends class_10017> {
    @Inject(method={"submitNameTag"}, at={@At(value="HEAD")}, cancellable=true)
    private void preSubmitNametag(S s2, class_4587 class_45872, class_11659 class_116592, class_12075 class_120752, CallbackInfo callbackInfo) {
        if (((class_10017)s2).field_53337 != null) {
            ((class_10017)s2).field_53337 = MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), ((class_10017)s2).field_53337, class_45872, class_116592, ((class_10017)s2).field_61820, callbackInfo, -1);
        }
    }

    @Inject(method={"submitNameTag"}, at={@At(value="RETURN")}, cancellable=true)
    private void postSubmitNametag(S s2, class_4587 class_45872, class_11659 class_116592, class_12075 class_120752, CallbackInfo callbackInfo) {
        if (((class_10017)s2).field_53337 != null) {
            MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), ((class_10017)s2).field_53337, class_45872, class_116592, ((class_10017)s2).field_61820, callbackInfo, 1);
        }
    }

    @Inject(method={"shouldShowName"}, at={@At(value="RETURN")}, cancellable=true)
    private void shouldShowName(T t, double d2, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.shouldShowEntityNametag(t, callbackInfoReturnable);
    }

    @Inject(method={"createRenderState(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;"}, at={@At(value="RETURN")})
    private void extractRenderState(T t, float f, CallbackInfoReturnable<class_10017> callbackInfoReturnable) {
        MixinHelper.onRenderEntityState(t, f, callbackInfoReturnable);
    }
}

