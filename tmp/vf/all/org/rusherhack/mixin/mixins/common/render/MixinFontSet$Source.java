package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_11768;
import net.minecraft.class_377.class_11641;
import org.rusherhack.mixin.util.ControlCharacterGlyph;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_11641.class})
public class MixinFontSet$Source {
   @Inject(
      method = {"getGlyph"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getCharacterGlyph(int var1, CallbackInfoReturnable<class_11768> var2) {
      if (var1 == 9 || var1 == 13) {
         var2.setReturnValue(ControlCharacterGlyph.INSTANCE);
      }
   }
}
