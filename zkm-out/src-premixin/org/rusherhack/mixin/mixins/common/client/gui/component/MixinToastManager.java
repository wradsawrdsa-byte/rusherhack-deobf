package org.rusherhack.mixin.mixins.common.client.gui.component;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.ToastManager;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ToastManager.class)
public class MixinToastManager {
   @Inject(method = "render", getMainArm = @At("HEAD"), cancellable = true)
   private void postRenderChat(GuiGraphics var1, CallbackInfo var2) {
      MixinHelper.onRenderOverlay(var2, 7);
   }
}
