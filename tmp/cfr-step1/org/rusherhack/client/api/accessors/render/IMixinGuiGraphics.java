/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11246
 *  net.minecraft.class_332
 *  net.minecraft.class_332$class_8214
 *  org.joml.Matrix3x2fStack
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_11246;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_332.class})
public interface IMixinGuiGraphics {
    @Accessor(value="scissorStack")
    public class_332.class_8214 getScissorStack();

    @Accessor(value="guiRenderState")
    public class_11246 getGuiRenderState();

    @Accessor(value="guiRenderState")
    @Mutable
    public void setGuiRenderState(class_11246 var1);

    @Accessor(value="pose")
    @Mutable
    public void setPose(Matrix3x2fStack var1);
}

