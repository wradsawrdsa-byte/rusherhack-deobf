package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_1728;
import net.minecraft.class_1915;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1728.class})
public interface IMixinMerchantMenu {
   @Accessor("trader")
   class_1915 getTrader();
}
