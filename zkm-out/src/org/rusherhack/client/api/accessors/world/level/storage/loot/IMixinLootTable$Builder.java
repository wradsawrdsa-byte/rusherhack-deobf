package org.rusherhack.client.api.accessors.world.level.storage.loot;

import com.google.common.collect.ImmutableList.Builder;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.LootPool;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.world.level.storage.loot.LootTable.Builder;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Builder.class)
public interface IMixinLootTable$Builder {
   @Accessor("pools")
   Builder<LootPool> getPools();

   @Accessor("functions")
   Builder<LootItemFunction> getFunctions();
}
