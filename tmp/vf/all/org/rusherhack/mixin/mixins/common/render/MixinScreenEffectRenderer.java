package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4603;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4603.class})
public class MixinScreenEffectRenderer {
   @Inject(
      method = {"renderItemActivationAnimation"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preRenderItemActivationAnimation(class_4587 var1, float var2, class_11659 var3, CallbackInfo var4) {
      MixinHelper.onRenderEffect(var4, 0);
   }

   @Inject(
      method = {"renderTex"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void preRenderTex(class_1058 var0, class_4587 var1, class_4597 var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 2);
   }

   @Inject(
      method = {"renderWater"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void preRenderWater(class_310 var0, class_4587 var1, class_4597 var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 2);
   }

   @Inject(
      method = {"renderFire"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void preRenderFire(class_4587 var0, class_4597 var1, class_1058 var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 2);
   }
}
