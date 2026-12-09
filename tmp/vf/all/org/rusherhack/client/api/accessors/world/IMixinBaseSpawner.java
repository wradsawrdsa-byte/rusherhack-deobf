package org.rusherhack.client.api.accessors.world;

import net.minecraft.class_1917;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1917.class})
public interface IMixinBaseSpawner {
   @Accessor("spawnDelay")
   int getSpawnDelay();
}
