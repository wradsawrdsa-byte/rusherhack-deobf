package org.rusherhack.client.api.accessors.world;

import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.PalettedContainer.class_6561;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PalettedContainer.class)
public interface IMixinPalettedContainer {
   @Accessor("data")
   class_6561<?> getData();
}
