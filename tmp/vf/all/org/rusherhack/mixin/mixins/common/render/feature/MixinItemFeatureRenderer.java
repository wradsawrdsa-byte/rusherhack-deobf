package org.rusherhack.mixin.mixins.common.render.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.class_11687;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_10444.class_10445;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_11687.class})
public class MixinItemFeatureRenderer {
   @WrapOperation(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;renderItem(Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II[ILjava/util/List;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V",
         ordinal = 0
      )}
   )
   private void onRenderBaseItem(
      class_811 var1,
      class_4587 var2,
      class_4597 var3,
      int var4,
      int var5,
      int[] var6,
      List<class_777> var7,
      class_1921 var8,
      class_10445 var9,
      Operation<Void> var10
   ) {
      if (!MixinHelper.shouldCancelBaseFeatureRendering()) {
         var10.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9});
      }
   }
}
