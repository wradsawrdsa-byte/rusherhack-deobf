package org.rusherhack.mixin.mixins.common.client.gui.screen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import java.util.List;
import net.minecraft.class_11908;
import net.minecraft.class_332;
import net.minecraft.class_4068;
import net.minecraft.class_437;
import net.minecraft.class_746;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_437.class})
public class MixinScreen {
   @Shadow
   @Final
   private List<class_4068> field_33816;

   @Inject(
      method = {"keyPressed"},
      at = {@At(
         value = "INVOKE_ASSIGN",
         target = "Lnet/minecraft/client/gui/screens/Screen;createArrowEvent(Lnet/minecraft/client/gui/navigation/ScreenDirection;)Lnet/minecraft/client/gui/navigation/FocusNavigationEvent$ArrowNavigation;"
      )},
      cancellable = true
   )
   private void preStupidArrowKeyShit(class_11908 var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.preStupidArrowKeyShitInScreens(var2);
   }

   @Inject(
      method = {"init(II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;init()V",
         shift = Shift.BEFORE
      )}
   )
   private void preScreenFirstInit(int var1, int var2, CallbackInfo var3) {
      MixinHelper.onScreenInit(class_437.class.cast(this), this.field_33816, -1, false);
   }

   @Inject(
      method = {"init(II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;init()V",
         shift = Shift.AFTER
      )}
   )
   private void postScreenFirstInit(int var1, int var2, CallbackInfo var3) {
      MixinHelper.onScreenInit(class_437.class.cast(this), this.field_33816, 1, false);
   }

   @Inject(
      method = {"init(II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;repositionElements()V",
         shift = Shift.BEFORE
      )}
   )
   private void preRepositionElements1(int var1, int var2, CallbackInfo var3) {
      MixinHelper.onScreenInit(class_437.class.cast(this), this.field_33816, -1, true);
   }

   @Inject(
      method = {"init(II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;repositionElements()V",
         shift = Shift.AFTER
      )}
   )
   private void postRepositionElements1(int var1, int var2, CallbackInfo var3) {
      MixinHelper.onScreenInit(class_437.class.cast(this), this.field_33816, 1, true);
   }

   @Inject(
      method = {"resize"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;repositionElements()V",
         shift = Shift.BEFORE
      )}
   )
   private void preRepositionElements2(CallbackInfo var1) {
      MixinHelper.onScreenInit(class_437.class.cast(this), this.field_33816, -1, true);
   }

   @Inject(
      method = {"resize"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;repositionElements()V",
         shift = Shift.AFTER
      )}
   )
   private void postRepositionElements2(CallbackInfo var1) {
      MixinHelper.onScreenInit(class_437.class.cast(this), this.field_33816, 1, true);
   }

   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderScreen(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      CallbackInfoReturnable var6 = new CallbackInfoReturnable("mouseX", true, var2);
      CallbackInfoReturnable var7 = new CallbackInfoReturnable("mouseY", true, var3);
      if (!MixinHelper.onRenderScreen(class_437.class.cast(this), var1, var6, var7, var4, 0)) {
         var5.cancel();
      }
   }

   @WrapMethod(
      method = {"renderWithTooltipAndSubtitles"}
   )
   private void onRenderScreenWithTooltip(class_332 var1, int var2, int var3, float var4, Operation<Void> var5) {
      CallbackInfoReturnable var6 = new CallbackInfoReturnable("mouseX", true, var2);
      CallbackInfoReturnable var7 = new CallbackInfoReturnable("mouseY", true, var3);
      if (MixinHelper.onRenderScreen(class_437.class.cast(this), var1, var6, var7, var4, -1)) {
         var5.call(new Object[]{var1, var6.getReturnValueI(), var7.getReturnValueI(), var4});
         MixinHelper.onRenderScreen(class_437.class.cast(this), var1, var6, var7, var4, 1);
      }
   }

   @Inject(
      method = {"renderBackground"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;renderBlurredBackground(Lnet/minecraft/client/gui/GuiGraphics;)V",
         shift = Shift.BEFORE
      )},
      cancellable = true,
      require = 0
   )
   private void preRenderScreenBackground(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      MixinHelper.onRenderScreenBackground(class_437.class.cast(this), var1, var5);
   }

   @Inject(
      method = {"renderTransparentBackground"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderTransparentBackground(class_332 var1, CallbackInfo var2) {
      MixinHelper.onRenderScreenBackground(class_437.class.cast(this), var1, var2);
   }

   @Inject(
      method = {"clickCommandAction"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void onClickCommand(class_746 var0, String var1, class_437 var2, CallbackInfo var3) {
      if (MixinHelper.onClickCommand(var1)) {
         var3.cancel();
      }
   }
}
