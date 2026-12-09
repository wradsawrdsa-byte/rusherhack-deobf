package org.rusherhack.client.api.accessors.world;

import net.minecraft.class_2841;
import net.minecraft.class_2841.class_6561;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2841.class})
public interface IMixinPalettedContainer {
   @Accessor("data")
   class_6561<?> getData();
}
