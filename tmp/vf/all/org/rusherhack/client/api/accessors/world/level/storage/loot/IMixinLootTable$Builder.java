package org.rusherhack.client.api.accessors.world.level.storage.loot;

import com.google.common.collect.ImmutableList.Builder;
import net.minecraft.class_117;
import net.minecraft.class_55;
import net.minecraft.class_52.class_53;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_53.class})
public interface IMixinLootTable$Builder {
   @Accessor("pools")
   Builder<class_55> getPools();

   @Accessor("functions")
   Builder<class_117> getFunctions();
}
