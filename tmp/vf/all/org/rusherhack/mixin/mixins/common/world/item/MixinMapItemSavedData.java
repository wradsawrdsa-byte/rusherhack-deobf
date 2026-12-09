package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.class_20;
import net.minecraft.class_22;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_22.class})
public class MixinMapItemSavedData {
   @Inject(
      method = {"getDecorations"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getMapDecorations(CallbackInfoReturnable<Iterable<class_20>> var1) {
      MixinHelper.getMapDecorations(var1);
   }
}
