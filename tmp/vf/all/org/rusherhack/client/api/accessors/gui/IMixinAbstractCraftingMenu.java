package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_1731;
import net.minecraft.class_8566;
import net.minecraft.class_9884;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_9884.class})
public interface IMixinAbstractCraftingMenu {
   @Accessor("craftSlots")
   class_8566 getCraftSlots();

   @Accessor("resultSlots")
   class_1731 getResultSlots();
}
