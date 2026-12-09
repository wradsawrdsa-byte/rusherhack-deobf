package org.rusherhack.client.api.accessors.world;

import net.minecraft.class_2580;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2580.class})
public interface IMixinBeaconBlockEntity {
   @Accessor("levels")
   int getLevels();
}
