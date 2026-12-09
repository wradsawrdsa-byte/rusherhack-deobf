package org.rusherhack.mixin.mixins.common.client.gui.screen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_11908;
import net.minecraft.class_1735;
import net.minecraft.class_332;
import net.minecraft.class_465;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_465.class})
public class MixinAbstractContainerScreen {
   @Inject(
      method = {"keyPressed"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;onClose()V",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void onContainerClose(class_11908 var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.onContainerClose(var2);
   }

   @WrapMethod(
      method = {"renderSlot"}
   )
   private void onRenderSlot(class_332 var1, class_1735 var2, int var3, int var4, Operation<Void> var5) {
      CallbackInfo var6 = new CallbackInfo("rusherhack_onRenderSlot", true);
      MixinHelper.onRenderItemSlot(var1, var2, -1, var6);
      if (!var6.isCancelled()) {
         var5.call(new Object[]{var1, var2, var3, var4});
         MixinHelper.onRenderItemSlot(var1, var2, 1, var6);
      }
   }
}
