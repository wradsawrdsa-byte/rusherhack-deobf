/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1869
 *  net.minecraft.class_8957
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world.item.crafting;

import net.minecraft.class_1869;
import net.minecraft.class_8957;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_1869.class})
public interface IMixinShapedRecipe {
    @Accessor(value="pattern")
    public class_8957 getPattern();
}

