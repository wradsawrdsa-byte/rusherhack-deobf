package org.rusherhack.client.api.accessors.world;

import net.minecraft.class_631;
import net.minecraft.class_631.class_3681;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_631.class})
public interface IMixinClientChunkCache {
   @Accessor("storage")
   class_3681 getStorage();
}
