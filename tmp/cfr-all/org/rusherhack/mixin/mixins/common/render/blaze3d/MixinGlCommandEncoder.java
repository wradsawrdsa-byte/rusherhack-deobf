/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_10860
 *  org.lwjgl.opengl.GL32
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render.blaze3d;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_10860;
import org.lwjgl.opengl.GL32;
import org.rusherhack.mixin.duck.ExtRenderPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_10860.class})
public abstract class MixinGlCommandEncoder {
    @Inject(method={"applyPipelineState"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/opengl/GlStateManager;_polygonMode(II)V")})
    private void applyPipelineState$lineSmooth(RenderPipeline renderPipeline, CallbackInfo callbackInfo) {
        if (((ExtRenderPipeline)renderPipeline).rusherhack$getLineSmooth()) {
            GL32.glEnable((int)2881);
            GL32.glHint((int)3155, (int)4354);
        } else {
            GL32.glDisable((int)2881);
        }
    }
}

