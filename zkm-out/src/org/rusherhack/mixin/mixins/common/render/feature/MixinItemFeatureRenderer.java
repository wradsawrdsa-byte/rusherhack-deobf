package org.rusherhack.mixin.mixins.common.render.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.item.ItemStackRenderState.class_10445;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemFeatureRenderer.class)
public class MixinItemFeatureRenderer {
   @WrapOperation(
      method = "render",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;renderItem(Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II[ILjava/util/List;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V",
         ordinal = 0
      )
   )
   private void onRenderBaseItem(
      ItemDisplayContext var1,
      PoseStack var2,
      MultiBufferSource var3,
      int var4,
      int var5,
      int[] var6,
      List<BakedQuad> var7,
      RenderType var8,
      class_10445 var9,
      Operation<Void> var10
   ) {
      if (!MixinHelper.shouldCancelBaseFeatureRendering()) {
         var10.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9});
      }
   }
}
