package org.rusherhack.mixin.mixins.common.client.gui;

import java.util.List;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5684;
import net.minecraft.class_8000;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_332.class})
public class MixinGuiGraphics {
   @Inject(
      method = {"renderTooltip"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preRenderTooltip(class_327 var1, List<class_5684> var2, int var3, int var4, class_8000 var5, @Nullable class_2960 var6, CallbackInfo var7) {
      MixinHelper.onRenderTooltip(class_332.class.cast(this), var2, var3, var4, var5, -1, var7);
   }

   @Inject(
      method = {"renderTooltip"},
      at = {@At("TAIL")},
      cancellable = true
   )
   private void postRenderTooltip(class_327 var1, List<class_5684> var2, int var3, int var4, class_8000 var5, @Nullable class_2960 var6, CallbackInfo var7) {
      MixinHelper.onRenderTooltip(class_332.class.cast(this), var2, var3, var4, var5, 1, var7);
   }
}
