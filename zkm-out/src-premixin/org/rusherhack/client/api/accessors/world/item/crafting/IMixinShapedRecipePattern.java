package org.rusherhack.client.api.accessors.world.item.crafting;

import java.util.Optional;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.item.crafting.ShapedRecipePattern.class_8958;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ShapedRecipePattern.class)
public interface IMixinShapedRecipePattern {
   @Accessor("data")
   Optional<class_8958> getData();
}
