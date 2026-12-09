/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_8957
 *  net.minecraft.class_8957$class_8958
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world.item.crafting;

import java.util.Optional;
import net.minecraft.class_8957;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_8957.class})
public interface IMixinShapedRecipePattern {
    @Accessor(value="data")
    public Optional<class_8957.class_8958> getData();
}

