package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.class_433;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_433.class})
public class MixinPauseScreen {
   @Inject(
      method = {"lambda$createPauseMenu$7"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onDisconnect(CallbackInfo var1) {
      MixinHelper.onDisconnect(-1, var1);
   }
}
