package org.rusherhack.client.api.accessors.world.level.storage.loot;

import com.google.common.collect.ImmutableList.Builder;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable.class_53;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_53.class)
public interface IMixinLootTable$Builder {
   @Accessor("pools")
   Builder<LootPool> getPools();

   @Accessor("functions")
   Builder<LootItemFunction> getFunctions();
}
