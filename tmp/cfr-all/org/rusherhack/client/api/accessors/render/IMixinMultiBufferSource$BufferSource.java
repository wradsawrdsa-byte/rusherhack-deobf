/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_9799
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_4597;
import net.minecraft.class_9799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_4597.class_4598.class})
public interface IMixinMultiBufferSource$BufferSource {
    @Accessor(value="sharedBuffer")
    public class_9799 getSharedBuffer();

    @Accessor(value="sharedBuffer")
    @Mutable
    public void setSharedBuffer(class_9799 var1);
}

