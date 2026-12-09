package org.rusherhack.mixin.mixins.common.world.item;

import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_2561;
import net.minecraft.class_1792.class_9635;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1799.class})
public class MixinItemStack {
   @Inject(
      method = {"getTooltipLines"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getItemTooltipLines(class_9635 var1, @Nullable class_1657 var2, class_1836 var3, CallbackInfoReturnable<List<class_2561>> var4) {
      MixinHelper.getItemTooltip(class_1799.class.cast(this), var4);
   }
}
