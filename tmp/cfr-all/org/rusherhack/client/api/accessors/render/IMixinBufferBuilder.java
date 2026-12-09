/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  net.minecraft.class_287
 *  net.minecraft.class_9799
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.render;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.class_287;
import net.minecraft.class_9799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_287.class})
public interface IMixinBufferBuilder {
    @Accessor(value="building")
    public boolean isBuilding();

    @Accessor(value="buffer")
    public class_9799 getBuffer();

    @Accessor(value="vertexPointer")
    public long getVertexPointer();

    @Invoker(value="beginVertex")
    public long invokeBeginVertex();

    @Accessor(value="format")
    public VertexFormat getFormat();
}

