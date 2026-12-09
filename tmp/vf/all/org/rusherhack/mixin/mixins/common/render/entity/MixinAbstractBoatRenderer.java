package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_10004;
import net.minecraft.class_10262;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_10262.class})
public class MixinAbstractBoatRenderer {
   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/BoatRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V"
      )}
   )
   private void render(class_10004 var1, class_4587 var2, class_11659 var3, class_12075 var4, CallbackInfo var5) {
      MixinHelper.onBoatScale(var2);
   }
}
