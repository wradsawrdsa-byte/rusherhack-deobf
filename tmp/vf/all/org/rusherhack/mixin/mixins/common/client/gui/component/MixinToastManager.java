package org.rusherhack.mixin.mixins.common.client.gui.component;

import net.minecraft.class_332;
import net.minecraft.class_374;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_374.class})
public class MixinToastManager {
   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void postRenderChat(class_332 var1, CallbackInfo var2) {
      MixinHelper.onRenderOverlay(var2, 7);
   }
}
