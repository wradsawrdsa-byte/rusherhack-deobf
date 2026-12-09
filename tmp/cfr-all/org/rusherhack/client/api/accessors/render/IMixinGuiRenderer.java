/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11228
 *  net.minecraft.class_11239
 *  net.minecraft.class_11256
 *  net.minecraft.class_4597$class_4598
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.render;

import java.util.Map;
import net.minecraft.class_11228;
import net.minecraft.class_11239;
import net.minecraft.class_11256;
import net.minecraft.class_4597;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_11228.class})
public interface IMixinGuiRenderer {
    @Accessor(value="bufferSource")
    public class_4597.class_4598 getBufferSource();

    @Accessor(value="pictureInPictureRenderers")
    public Map<Class<? extends class_11256>, class_11239<?>> getPictureInPictureRenderers();

    @Accessor(value="pictureInPictureRenderers")
    @Mutable
    public void setPictureInPictureRenderers(Map<Class<? extends class_11256>, class_11239<?>> var1);
}

