package org.rusherhack.client.api.accessors.world.level.storage.loot.entries;

import java.util.List;
import net.minecraft.class_5341;
import net.minecraft.class_79;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_79.class})
public interface IMixinLootPoolEntryContainer {
   @Accessor("conditions")
   List<class_5341> getConditions();
}
