package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_238;
import net.minecraft.class_2394;
import net.minecraft.class_638;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_702.class})
public class MixinParticleEngine {
   @Shadow
   protected class_638 field_3834;

   @Inject(
      method = {"createParticle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void createParticle(
      class_2394 var1, double var2, double var4, double var6, double var8, double var10, double var12, CallbackInfoReturnable<class_703> var14
   ) {
      MixinHelper.addParticle(var1, var2, var4, var6, var14);
   }

   @Inject(
      method = {"add"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void add(class_703 var1, CallbackInfo var2) {
      class_238 var3 = var1.method_3064();
      double var4 = var3.field_1320 - (var3.field_1320 - var3.field_1323) / 2.0;
      double var6 = var3.field_1324 - (var3.field_1324 - var3.field_1321) / 2.0;
      MixinHelper.addParticle(var1, var4, var3.field_1322, var6, var2);
   }
}
