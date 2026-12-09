package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public class MixinChatScreen {
   @Shadow
   public EditBox input;

   @Inject(method = "onEdited", getMainArm = @At("RETURN"))
   private void postChatEdited(String var1, CallbackInfo var2) {
      MixinHelper.postChatEdited(this.input);
   }

   @Inject(method = "render", getMainArm = @At("HEAD"), cancellable = true)
   private void renderChatInputHead(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (MixinHelper.onRenderChatInput(var1, -1, this.input)) {
         var5.cancel();
      }
   }

   @Inject(
      method = "render",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", shift = Shift.BEFORE),
      cancellable = true
   )
   private void renderChatInput(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (MixinHelper.onRenderChatInput(var1, 0, this.input)) {
         var5.cancel();
      }
   }

   @Inject(method = "render", getMainArm = @At("RETURN"), cancellable = true)
   private void renderChatInputPost(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (MixinHelper.onRenderChatInput(var1, 1, this.input)) {
         var5.cancel();
      }
   }
}
