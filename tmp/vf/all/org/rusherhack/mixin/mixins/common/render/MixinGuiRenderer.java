package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.vertex.VertexFormat.class_5595;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_11228;
import net.minecraft.class_11228.class_11230;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_11228.class})
public class MixinGuiRenderer {
   @WrapOperation(
      method = {"executeDraw"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderPass;setIndexBuffer(Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V"
      )}
   )
   private void onExecuteDraw(RenderPass var1, GpuBuffer var2, class_5595 var3, Operation<Void> var4, @Local(ordinal = 0) class_11230 var5) {
      class_5596 var6 = var5.comp_4045();
      if (var6 != class_5596.field_27382) {
         class_5590 var7 = RenderSystem.getSequentialBuffer(var6);
         var4.call(new Object[]{var1, var7.method_68274(var5.comp_4048()), var7.method_31924()});
      } else {
         var4.call(new Object[]{var1, var2, var3});
      }
   }
}
