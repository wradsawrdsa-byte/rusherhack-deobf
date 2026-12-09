package org.rusherhack.mixin.mixins.common.client.gui.overlay;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossHealthOverlay.class)
public class MixinBossHealthOverlay {
   @Inject(method = "render", getMainArm = @At("HEAD"), cancellable = true)
   public void render(GuiGraphics var1, CallbackInfo var2) {
      MixinHelper.onRenderOverlay(var2, 6);
   }
}
