package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_10040;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import net.minecraft.class_915;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_915.class})
public class MixinItemFrameRenderer {
   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void preRender(class_10040 var1, class_4587 var2, class_11659 var3, class_12075 var4, CallbackInfo var5) {
      if (MixinHelper.shouldCancelItemFramePart(0)) {
         var1.field_53333 = true;
      }

      if (MixinHelper.shouldCancelItemFramePart(1)) {
         var1.field_55314.method_65605();
      }
   }
}
