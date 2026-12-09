/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexFormatElement
 *  net.minecraft.class_287
 *  net.minecraft.class_4588
 *  org.lwjgl.system.MemoryUtil
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.rusherhack.mixin.mixins.common.render.blaze3d;

import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.class_287;
import net.minecraft.class_4588;
import org.lwjgl.system.MemoryUtil;
import org.rusherhack.mixin.duck.ExtBufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={class_287.class})
public abstract class MixinBufferBuilder
implements ExtBufferBuilder {
    @Shadow
    private static void method_60797(long l, int n) {
    }

    @Shadow
    public abstract long method_60798(VertexFormatElement var1);

    @Override
    public class_4588 rusherhack$setRadius(float f) {
        long l = this.method_60798(RADIUS_VERTEX_ATTRIBUTE_ELEMENT);
        if (l != -1L) {
            MemoryUtil.memPutFloat((long)l, (float)f);
        }
        return (class_4588)class_287.class.cast(this);
    }

    @Override
    public class_4588 rusherhack$setOutlineColor(int n) {
        long l = this.method_60798(OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT);
        if (l != -1L) {
            MixinBufferBuilder.method_60797(l, n);
        }
        return (class_4588)class_287.class.cast(this);
    }

    @Override
    public class_4588 rusherhack$setLocalCoord(float f, float f2) {
        long l = this.method_60798(LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT);
        if (l != -1L) {
            MemoryUtil.memPutFloat((long)l, (float)f);
            MemoryUtil.memPutFloat((long)(l + 4L), (float)f2);
        }
        return (class_4588)class_287.class.cast(this);
    }

    @Override
    public class_4588 rusherhack$setDimensions(float f, float f2) {
        long l = this.method_60798(DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT);
        if (l != -1L) {
            MemoryUtil.memPutFloat((long)l, (float)f);
            MemoryUtil.memPutFloat((long)(l + 4L), (float)f2);
        }
        return (class_4588)class_287.class.cast(this);
    }
}

