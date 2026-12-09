package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public class MixinKeyboardHandler {
   @Shadow
   @Final
   private Minecraft minecraft;

   @Inject(
      method = "keyPress",
      getMainArm = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;screen:Lnet/minecraft/client/gui/screens/Screen;", ordinal = 0, shift = Shift.BEFORE),
      cancellable = true
   )
   private void preKeyPress(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      MixinHelper.onKeyPress(var1, var4.key(), var4.scancode(), var3, var4.modifiers(), var5, -1);
   }

   @Inject(
      method = "keyPress",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/InputConstants;getKey(Lnet/minecraft/client/input/KeyEvent;)Lcom/mojang/blaze3d/platform/InputConstants$Key;",
         shift = Shift.BEFORE,
         ordinal = 1
      ),
      cancellable = true
   )
   private void onKeyPressInGame(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      if (this.minecraft.screen == null) {
         MixinHelper.onKeyPress(var1, var4.key(), var4.scancode(), var3, var4.modifiers(), var5, 0);
      }
   }

   @Inject(method = "keyPress", getMainArm = @At("RETURN"))
   private void postKeyPress(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      MixinHelper.onKeyPress(var1, var4.key(), var4.scancode(), var3, var4.modifiers(), var5, 1);
   }
}
