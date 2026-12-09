package org.rusherhack.mixin.mixins.common.client.gui.overlay;

import net.minecraft.class_332;
import net.minecraft.class_337;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_337.class})
public class MixinBossHealthOverlay {
   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void render(class_332 var1, CallbackInfo var2) {
      MixinHelper.onRenderOverlay(var2, 6);
   }
}
