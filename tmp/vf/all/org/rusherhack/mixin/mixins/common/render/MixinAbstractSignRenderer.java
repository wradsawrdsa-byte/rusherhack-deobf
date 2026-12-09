package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_10529;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_10529.class})
public class MixinAbstractSignRenderer {
   @Inject(
      method = {"submitSignText"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderSignText(CallbackInfo var1) {
      MixinHelper.onRenderSignText(var1);
   }
}
