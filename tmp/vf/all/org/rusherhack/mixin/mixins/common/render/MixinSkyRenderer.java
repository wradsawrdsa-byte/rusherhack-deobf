package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_12076;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_9975;
import net.minecraft.class_2874.class_12326;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9975.class})
public class MixinSkyRenderer {
   @Inject(
      method = {"extractRenderState"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/SkyRenderState;skybox:Lnet/minecraft/world/level/dimension/DimensionType$Skybox;",
         opcode = 181,
         shift = Shift.AFTER
      )}
   )
   private void extractRenderState(class_638 var1, float var2, class_4184 var3, class_12076 var4, CallbackInfo var5) {
      if (MixinHelper.shouldUseCustomSky()) {
         var4.field_64464 = class_12326.field_64386;
      }
   }
}
