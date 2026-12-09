/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1856
 *  net.minecraft.class_1867
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world.item.crafting;

import java.util.List;
import net.minecraft.class_1856;
import net.minecraft.class_1867;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_1867.class})
public interface IMixinShapelessRecipe {
    @Accessor(value="ingredients")
    public List<class_1856> getIngredients();
}

