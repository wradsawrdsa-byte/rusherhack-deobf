/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.class_11231
 *  net.minecraft.class_11243
 *  net.minecraft.class_11767
 *  net.minecraft.class_12137
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.client.gui.render.state;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_11231;
import net.minecraft.class_11243;
import net.minecraft.class_11767;
import net.minecraft.class_12137;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_11243.class})
public abstract class MixinGlyphRenderState {
    @Shadow
    public abstract class_11767 comp_4637();

    @Inject(method={"textureSetup"}, at={@At(value="HEAD")}, cancellable=true)
    private void textureSetup(CallbackInfoReturnable<class_11231> callbackInfoReturnable) {
        String string;
        try (GpuTextureView gpuTextureView = this.comp_4637().comp_4629();){
            string = gpuTextureView.texture().getLabel();
        }
        if (string == null || !string.startsWith("rusherhack:custom_font/")) {
            return;
        }
        callbackInfoReturnable.setReturnValue((Object)class_11231.method_70902((GpuTextureView)this.comp_4637().comp_4629(), (class_12137)RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)));
    }
}

