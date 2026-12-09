package org.rusherhack.mixin.mixins.common.client.gui;

import java.util.List;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphics.class)
public class MixinGuiGraphics {
   @Inject(method = "renderTooltip", getMainArm = @At("HEAD"), cancellable = true)
   private void preRenderTooltip(Font var1, List<ClientTooltipComponent> var2, int var3, int var4, ClientTooltipPositioner var5, @Nullable Identifier var6, CallbackInfo var7) {
      MixinHelper.onRenderTooltip(GuiGraphics.class.cast(this), var2, var3, var4, var5, -1, var7);
   }

   @Inject(method = "renderTooltip", getMainArm = @At("TAIL"), cancellable = true)
   private void postRenderTooltip(Font var1, List<ClientTooltipComponent> var2, int var3, int var4, ClientTooltipPositioner var5, @Nullable Identifier var6, CallbackInfo var7) {
      MixinHelper.onRenderTooltip(GuiGraphics.class.cast(this), var2, var3, var4, var5, 1, var7);
   }
}
