package org.rusherhack.mixin.mixins.common.client.input;

import net.minecraft.class_11910;
import net.minecraft.class_1661;
import net.minecraft.class_312;
import org.joml.Vector2i;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin({class_312.class})
public class MixinMouseHandler {
   @Inject(
      method = {"onButton"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;set(Lcom/mojang/blaze3d/platform/InputConstants$Key;Z)V",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void onMousePress(long var1, class_11910 var3, int var4, CallbackInfo var5) {
      MixinHelper.onMousePress(var1, var3.comp_4801(), var4, var3.comp_4797(), var5, 0);
   }

   @Inject(
      method = {"onButton"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;getOverlay()Lnet/minecraft/client/gui/screens/Overlay;",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void onMousePress2(long var1, class_11910 var3, int var4, CallbackInfo var5) {
      MixinHelper.onMousePress(var1, var3.comp_4801(), var4, var3.comp_4797(), var5, -1);
   }

   @Inject(
      method = {"onScroll"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;screen:Lnet/minecraft/client/gui/screens/Screen;",
         ordinal = 0,
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void onMouseScroll(long var1, double var3, double var5, CallbackInfo var7) {
      MixinHelper.onMouseScroll(var1, var3, var5, var7);
   }

   @Inject(
      method = {"onScroll"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Inventory;setSelectedSlot(I)V",
         shift = Shift.BEFORE
      )},
      cancellable = true,
      locals = LocalCapture.CAPTURE_FAILSOFT
   )
   private void onHotbarScroll(
      long var1,
      double var3,
      double var5,
      CallbackInfo var7,
      boolean var8,
      double var9,
      double var11,
      double var13,
      Vector2i var15,
      int var16,
      class_1661 var17
   ) {
      MixinHelper.onHotbarScroll((double)var16, var7);
   }

   @Inject(
      method = {"onMove"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;isWindowActive()Z",
         ordinal = 0,
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void onMouseMove(long var1, double var3, double var5, CallbackInfo var7) {
      MixinHelper.onMouseMove(var1, var3, var5, var7);
   }
}
