/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.class_11793
 *  net.minecraft.class_4587
 *  net.minecraft.class_4588
 *  net.minecraft.class_630
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.rusherhack.mixin.mixins.common.render.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_11793;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={class_11793.class})
public class MixinModelPartFeatureRenderer {
    @WrapOperation(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V", ordinal=0)})
    private void onRenderBaseModelPart(class_630 class_6302, class_4587 class_45872, class_4588 class_45882, int n, int n2, int n3, Operation<Void> operation) {
        if (!MixinHelper.shouldCancelBaseFeatureRendering()) {
            operation.call(new Object[]{class_6302, class_45872, class_45882, n, n2, n3});
        }
    }
}

