package org.rusherhack.mixin.mixins.common.render.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.model.Model;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ModelFeatureRenderer.class)
public class MixinModelFeatureRenderer {
   @WrapOperation(
      method = "renderModel",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/Model;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V",
         ordinal = 0
      )
   )
   private void onRenderBaseModel(Model var1, PoseStack var2, VertexConsumer var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (!MixinHelper.shouldCancelBaseFeatureRendering()) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }
}
