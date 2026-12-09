/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_4184
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_4184.class})
public interface IMixinCamera {
    @Invoker(value="setPosition")
    public void invokeSetPosition(double var1, double var3, double var5);

    @Invoker(value="setRotation")
    public void invokeSetRotation(float var1, float var2);
}

