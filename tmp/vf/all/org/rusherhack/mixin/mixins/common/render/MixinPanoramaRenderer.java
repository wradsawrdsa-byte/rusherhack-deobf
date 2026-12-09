package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_332;
import net.minecraft.class_766;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_766.class})
public class MixinPanoramaRenderer {
   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderPanorama(class_332 var1, int var2, int var3, boolean var4, CallbackInfo var5) {
      MixinHelper.onRenderPanorama(var1, var5);
   }
}
