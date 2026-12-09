package org.rusherhack.mixin.mixins.common.render;

import java.util.List;
import net.minecraft.class_10889;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_776;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_776.class})
public class MixinBlockRenderDispatcher {
   @Inject(
      method = {"renderBatched"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderBatched(
      class_2680 var1, class_2338 var2, class_1920 var3, class_4587 var4, class_4588 var5, boolean var6, List<class_10889> var7, CallbackInfo var8
   ) {
      MixinHelper.onRenderBlock(var1, var8);
   }

   @Inject(
      method = {"renderLiquid"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderLiquid(class_2338 var1, class_1920 var2, class_4588 var3, class_2680 var4, class_3610 var5, CallbackInfo var6) {
      MixinHelper.onRenderBlock(var4, var6);
   }
}
