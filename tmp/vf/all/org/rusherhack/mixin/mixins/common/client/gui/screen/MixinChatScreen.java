package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_408;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_408.class})
public class MixinChatScreen {
   @Shadow
   protected class_342 field_2382;

   @Inject(
      method = {"onEdited"},
      at = {@At("RETURN")}
   )
   private void postChatEdited(String var1, CallbackInfo var2) {
      MixinHelper.postChatEdited(this.field_2382);
   }

   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderChatInputHead(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (MixinHelper.onRenderChatInput(var1, -1, this.field_2382)) {
         var5.cancel();
      }
   }

   @Inject(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void renderChatInput(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (MixinHelper.onRenderChatInput(var1, 0, this.field_2382)) {
         var5.cancel();
      }
   }

   @Inject(
      method = {"render"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void renderChatInputPost(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (MixinHelper.onRenderChatInput(var1, 1, this.field_2382)) {
         var5.cancel();
      }
   }
}
