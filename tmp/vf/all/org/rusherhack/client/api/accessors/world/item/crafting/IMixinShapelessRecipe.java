package org.rusherhack.client.api.accessors.world.item.crafting;

import java.util.List;
import net.minecraft.class_1856;
import net.minecraft.class_1867;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1867.class})
public interface IMixinShapelessRecipe {
   @Accessor("ingredients")
   List<class_1856> getIngredients();
}
