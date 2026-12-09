package org.rusherhack.client.api.accessors.world.level.storage.loot.functions;

import net.minecraft.class_1887;
import net.minecraft.class_6880;
import net.minecraft.class_94;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_94.class})
public interface IMixinApplyBonusCount {
   @Accessor("enchantment")
   class_6880<class_1887> getEnchantment();
}
