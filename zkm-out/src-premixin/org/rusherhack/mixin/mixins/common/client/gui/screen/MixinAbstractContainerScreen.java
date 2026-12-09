package org.rusherhack.mixin.mixins.common.client.gui.screen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.Slot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerScreen.class)
public class MixinAbstractContainerScreen {
   @Inject(
      method = "keyPressed",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;onClose()V", shift = Shift.BEFORE),
      cancellable = true
   )
   private void onContainerClose(KeyEvent var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.onContainerClose(var2);
   }

   @WrapMethod(method = "renderSlot")
   private void onRenderSlot(GuiGraphics var1, Slot var2, int var3, int var4, Operation<Void> var5) {
      CallbackInfo var6 = new CallbackInfo("rusherhack_onRenderSlot", true);
      MixinHelper.onRenderItemSlot(var1, var2, -1, var6);
      if (!var6.isCancelled()) {
         var5.call(new Object[]{var1, var2, var3, var4});
         MixinHelper.onRenderItemSlot(var1, var2, 1, var6);
      }
   }
}
