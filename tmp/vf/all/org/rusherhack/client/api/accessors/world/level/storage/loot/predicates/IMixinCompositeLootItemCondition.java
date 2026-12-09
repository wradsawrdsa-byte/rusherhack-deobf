package org.rusherhack.client.api.accessors.world.level.storage.loot.predicates;

import java.util.List;
import net.minecraft.class_186;
import net.minecraft.class_5341;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_186.class})
public interface IMixinCompositeLootItemCondition {
   @Accessor("terms")
   List<class_5341> getTerms();
}
