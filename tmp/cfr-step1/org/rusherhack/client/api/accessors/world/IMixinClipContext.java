/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_3726
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world;

import net.minecraft.class_3726;
import net.minecraft.class_3959;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_3959.class})
public interface IMixinClipContext {
    @Accessor(value="block")
    public class_3959.class_3960 getBlock();

    @Accessor(value="fluid")
    public class_3959.class_242 getFluid();

    @Accessor(value="collisionContext")
    public class_3726 getCollisionContext();
}

