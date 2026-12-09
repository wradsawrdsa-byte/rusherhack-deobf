package org.rusherhack.mixin.mixins.common.client.gui;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.Font;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.client.gui.GuiGraphics$RenderingTextCollector")
public class MixinRenderingTextCollector {
   @ModifyExpressionValue(
      method = "accept(Lnet/minecraft/client/gui/TextAlignment;IILnet/minecraft/client/gui/ActiveTextCollector$Parameters;Lnet/minecraft/util/FormattedCharSequence;)V",
      getMainArm = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;font:Lnet/minecraft/client/gui/Font;")
   )
   private Font modifyTextRendererFont(Font var1) {
      return MixinHelper.getChatFont(var1);
   }

   @ModifyExpressionValue(
      method = "acceptScrolling(Lnet/minecraft/network/chat/Component;IIIIILnet/minecraft/client/gui/ActiveTextCollector$Parameters;)V",
      getMainArm = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;font:Lnet/minecraft/client/gui/Font;")
   )
   private Font modifyScrollingTextRendererFont(Font var1) {
      return MixinHelper.getChatFont(var1);
   }
}
