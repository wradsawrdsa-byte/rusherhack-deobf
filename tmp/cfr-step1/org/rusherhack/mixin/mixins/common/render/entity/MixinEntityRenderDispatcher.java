/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.class_10017
 *  net.minecraft.class_11659
 *  net.minecraft.class_12075
 *  net.minecraft.class_1297
 *  net.minecraft.class_4587
 *  net.minecraft.class_897
 *  net.minecraft.class_898
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_897;
import net.minecraft.class_898;
import org.rusherhack.mixin.MixinHelper;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_898.class})
public class MixinEntityRenderDispatcher<E extends class_1297, S extends class_10017> {
    @Inject(method={"extractEntity"}, at={@At(value="RETURN")})
    private void extractEntity(E e, float f, CallbackInfoReturnable<class_10017> callbackInfoReturnable) {
        MixinHelper.setEntityRenderStateEntity((class_10017)callbackInfoReturnable.getReturnValue(), e, f);
    }

    @Inject(method={"submit"}, at={@At(value="HEAD")}, cancellable=true)
    private void preSubmit(class_10017 class_100172, class_12075 class_120752, double d2, double d3, double d4, class_4587 class_45872, class_11659 class_116592, CallbackInfo callbackInfo) {
        class_1297 class_12972 = MixinHelper.getEntityRenderStateEntity(class_100172);
        if (class_12972 == null) {
            return;
        }
        boolean bl = MixinHelper.onRenderEntity(class_12972, class_100172, d2, d3, d4, class_45872, class_116592, callbackInfo, -1);
        if (class_100172 instanceof ExtEntityRenderState) {
            ExtEntityRenderState extEntityRenderState = (ExtEntityRenderState)class_100172;
            extEntityRenderState.rusherhack$setShouldRenderModel(bl);
        }
    }

    @Inject(method={"submit"}, at={@At(value="RETURN")})
    private void postSubmit(class_10017 class_100172, class_12075 class_120752, double d2, double d3, double d4, class_4587 class_45872, class_11659 class_116592, CallbackInfo callbackInfo) {
        class_1297 class_12972 = MixinHelper.getEntityRenderStateEntity(class_100172);
        if (class_12972 != null) {
            MixinHelper.onRenderEntity(class_12972, class_100172, d2, d3, d4, class_45872, class_116592, callbackInfo, 1);
        }
    }

    @WrapOperation(method={"submit"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/entity/EntityRenderer;submit(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V")})
    private void submit(class_897<?, ?> class_8972, class_10017 class_100172, class_4587 class_45872, class_11659 class_116592, class_12075 class_120752, Operation<Void> operation) {
        ExtEntityRenderState extEntityRenderState;
        class_1297 class_12972 = MixinHelper.getEntityRenderStateEntity(class_100172);
        if (class_12972 == null) {
            operation.call(new Object[]{class_8972, class_100172, class_45872, class_116592, class_120752});
            return;
        }
        class_11659 class_116593 = MixinHelper.onRenderEntityMain(class_12972, class_100172, class_45872, class_116592);
        if (class_100172 instanceof ExtEntityRenderState && !(extEntityRenderState = (ExtEntityRenderState)class_100172).rusherhack$shouldRenderModel()) {
            return;
        }
        operation.call(new Object[]{class_8972, class_100172, class_45872, class_116593, class_120752});
    }
}

