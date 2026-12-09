/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11228
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_757
 *  net.minecraft.class_758
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_11228;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_758;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_757.class})
public interface IMixinGameRenderer {
    @Accessor(value="renderBlockOutline")
    public void setRenderBlockOutline(boolean var1);

    @Accessor(value="fogRenderer")
    public class_758 getFogRenderer();

    @Accessor(value="guiRenderer")
    public class_11228 getGuiRenderer();

    @Invoker(value="bobView")
    public void invokeBobView(class_4587 var1, float var2);

    @Invoker(value="getFov")
    public float invokeGetFov(class_4184 var1, float var2, boolean var3);
}

