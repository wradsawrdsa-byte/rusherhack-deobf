package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public class MixinKeyboardHandler {
   @Shadow
   @Final
   private class_310 field_1678;

   @Inject(
      method = {"keyPress"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;screen:Lnet/minecraft/client/gui/screens/Screen;",
         ordinal = 0,
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void preKeyPress(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      MixinHelper.onKeyPress(var1, var4.comp_4795(), var4.comp_4796(), var3, var4.comp_4797(), var5, -1);
   }

   @Inject(
      method = {"keyPress"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/InputConstants;getKey(Lnet/minecraft/client/input/KeyEvent;)Lcom/mojang/blaze3d/platform/InputConstants$Key;",
         shift = Shift.BEFORE,
         ordinal = 1
      )},
      cancellable = true
   )
   private void onKeyPressInGame(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      if (this.field_1678.field_1755 == null) {
         MixinHelper.onKeyPress(var1, var4.comp_4795(), var4.comp_4796(), var3, var4.comp_4797(), var5, 0);
      }
   }

   @Inject(
      method = {"keyPress"},
      at = {@At("RETURN")}
   )
   private void postKeyPress(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      MixinHelper.onKeyPress(var1, var4.comp_4795(), var4.comp_4796(), var3, var4.comp_4797(), var5, 1);
   }
}
