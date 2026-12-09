/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package org.rusherhack.mixin.mixins.common.render.blaze3d;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import org.rusherhack.mixin.duck.ExtRenderPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={RenderPipeline.class})
public abstract class MixinRenderPipeline
implements ExtRenderPipeline {
    @Unique
    private boolean rusherhack$lineSmooth;

    @Override
    public void rusherhack$setLineSmooth(boolean bl) {
        this.rusherhack$lineSmooth = bl;
    }

    @Override
    public boolean rusherhack$getLineSmooth() {
        return this.rusherhack$lineSmooth;
    }
}

