/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.render;

import java.util.List;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_4587.class})
public interface IMixinPoseStack {
    @Accessor(value="poses")
    public List<class_4587.class_4665> getPoseStack();

    @Accessor(value="poses")
    @Mutable
    public void setPoseStack(List<class_4587.class_4665> var1);
}

