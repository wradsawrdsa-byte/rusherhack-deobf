/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10865
 *  net.minecraft.class_12289
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_10865;
import net.minecraft.class_12289;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_10865.class})
public interface IMixinGlDevice {
    @Accessor(value="defaultShaderSource")
    public class_12289 getDefaultShaderSource();
}

