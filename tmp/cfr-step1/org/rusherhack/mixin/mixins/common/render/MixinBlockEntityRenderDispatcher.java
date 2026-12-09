/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  net.minecraft.class_11659
 *  net.minecraft.class_11683$class_11792
 *  net.minecraft.class_11954
 *  net.minecraft.class_12075
 *  net.minecraft.class_2586
 *  net.minecraft.class_4587
 *  net.minecraft.class_824
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_11659;
import net.minecraft.class_11683;
import net.minecraft.class_11954;
import net.minecraft.class_12075;
import net.minecraft.class_2586;
import net.minecraft.class_4587;
import net.minecraft.class_824;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_824.class})
public class MixinBlockEntityRenderDispatcher {
    @Inject(method={"tryExtractRenderState"}, at={@At(value="RETURN")})
    private <E extends class_2586, S extends class_11954> void tryExtractRenderState(E e, float f, @Nullable class_11683.class_11792 class_117922, CallbackInfoReturnable<S> callbackInfoReturnable) {
        if (callbackInfoReturnable.getReturnValue() != null) {
            MixinHelper.setBlockEntityRenderStateBlockEntity((class_11954)callbackInfoReturnable.getReturnValue(), e, f);
        }
    }

    @WrapMethod(method={"submit"})
    private void onSubmit(class_11954 class_119542, class_4587 class_45872, class_11659 class_116592, class_12075 class_120752, Operation<Void> operation) {
        class_2586 class_25862 = MixinHelper.getBlockEntityRenderStateBlockEntity(class_119542);
        if (class_25862 == null) {
            operation.call(new Object[]{class_119542, class_45872, class_116592, class_120752});
            return;
        }
        EventRenderBlockEntity eventRenderBlockEntity = MixinHelper.onRenderBlockEntity(class_25862, class_119542, class_45872, class_116592, -1);
        if (eventRenderBlockEntity.isCancelled()) {
            return;
        }
        EventRenderBlockEntity eventRenderBlockEntity2 = MixinHelper.onRenderBlockEntity(class_25862, class_119542, class_45872, class_116592, 0);
        if (eventRenderBlockEntity2.isCancelled()) {
            return;
        }
        operation.call(new Object[]{class_119542, class_45872, eventRenderBlockEntity2.getNodeCollector() != null ? eventRenderBlockEntity2.getNodeCollector() : class_116592, class_120752});
        MixinHelper.onRenderBlockEntity(class_25862, class_119542, class_45872, class_116592, 1);
    }
}

