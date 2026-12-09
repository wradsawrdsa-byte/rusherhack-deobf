package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.class_1736;
import net.minecraft.class_1799;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1736.class})
public class MixinShulkerBoxSlot {
   @Inject(
      method = {"mayPlace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void mayPlace(class_1799 var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.mayPlaceInShulkerSlot(var2);
   }
}
