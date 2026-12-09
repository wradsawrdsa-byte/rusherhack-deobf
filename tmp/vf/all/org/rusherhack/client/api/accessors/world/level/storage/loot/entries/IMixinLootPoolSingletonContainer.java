package org.rusherhack.client.api.accessors.world.level.storage.loot.entries;

import java.util.List;
import net.minecraft.class_117;
import net.minecraft.class_85;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_85.class})
public interface IMixinLootPoolSingletonContainer {
   @Accessor("functions")
   List<class_117> getFunctions();
}
