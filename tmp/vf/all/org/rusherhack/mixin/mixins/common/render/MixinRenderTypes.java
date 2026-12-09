package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_12249;
import net.minecraft.class_1921;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_12249.class})
public class MixinRenderTypes {
   @Inject(
      method = {"armorEntityGlint"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void armorEntityGlint(CallbackInfoReturnable<class_1921> var0) {
      if (MixinHelper.shouldUseStrongGlint()) {
         var0.setReturnValue(class_12249.method_75997());
      }
   }
}
