package org.rusherhack.mixin.mixins.common.render.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_11793;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_11793.class})
public class MixinModelPartFeatureRenderer {
   @WrapOperation(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V",
         ordinal = 0
      )}
   )
   private void onRenderBaseModelPart(class_630 var1, class_4587 var2, class_4588 var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (!MixinHelper.shouldCancelBaseFeatureRendering()) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }
}
