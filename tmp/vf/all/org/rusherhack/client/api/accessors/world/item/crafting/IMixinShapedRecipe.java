package org.rusherhack.client.api.accessors.world.item.crafting;

import net.minecraft.class_1869;
import net.minecraft.class_8957;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1869.class})
public interface IMixinShapedRecipe {
   @Accessor("pattern")
   class_8957 getPattern();
}
