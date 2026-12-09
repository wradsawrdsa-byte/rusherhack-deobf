package org.rusherhack.client.api.accessors.world.item.crafting;

import java.util.Optional;
import net.minecraft.class_8957;
import net.minecraft.class_8957.class_8958;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_8957.class})
public interface IMixinShapedRecipePattern {
   @Accessor("data")
   Optional<class_8958> getData();
}
