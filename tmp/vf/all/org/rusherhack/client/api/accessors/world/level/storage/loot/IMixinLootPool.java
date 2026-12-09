package org.rusherhack.client.api.accessors.world.level.storage.loot;

import java.util.List;
import net.minecraft.class_5341;
import net.minecraft.class_55;
import net.minecraft.class_79;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_55.class})
public interface IMixinLootPool {
   @Accessor("entries")
   List<class_79> getEntries();

   @Accessor("conditions")
   List<class_5341> getConditions();
}
