/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_4587
 *  net.minecraft.class_4588
 *  net.minecraft.class_630
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render.model;

import java.awt.Color;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_630.class})
public class MixinModelPart {
    @Unique
    private Color rh_currentModelColor = null;

    @Inject(method={"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"}, at={@At(value="HEAD")})
    private void preRenderModelPart(class_4587 class_45872, class_4588 class_45882, int n, int n2, int n3, CallbackInfo callbackInfo) {
        this.rh_currentModelColor = MixinHelper.getCurrentModelColor();
    }

    @ModifyVariable(method={"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"}, at=@At(value="FIELD", target="Lnet/minecraft/client/model/geom/ModelPart;visible:Z", shift=At.Shift.BEFORE), argsOnly=true, ordinal=2, require=0)
    private int modifyColor(int n) {
        if (this.rh_currentModelColor != null) {
            return this.rh_currentModelColor.getRGB();
        }
        return n;
    }
}

