package org.rusherhack.mixin.mixins.common.render.blaze3d;

import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.lwjgl.system.MemoryUtil;
import org.rusherhack.mixin.duck.ExtBufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(BufferBuilder.class)
public abstract class MixinBufferBuilder implements ExtBufferBuilder {
   @Shadow
   private static void putRgba(long var0, int var2) {
   }

   @Shadow
   public abstract long beginElement(VertexFormatElement var1);

   @Override
   public VertexConsumer rusherhack$setRadius(float var1) {
      long var2 = this.beginElement(RADIUS_VERTEX_ATTRIBUTE_ELEMENT);
      if (var2 != -1L) {
         MemoryUtil.memPutFloat(var2, var1);
      }

      return BufferBuilder.class.cast(this);
   }

   @Override
   public VertexConsumer rusherhack$setOutlineColor(int var1) {
      long var2 = this.beginElement(OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT);
      if (var2 != -1L) {
         putRgba(var2, var1);
      }

      return BufferBuilder.class.cast(this);
   }

   @Override
   public VertexConsumer rusherhack$setLocalCoord(float var1, float var2) {
      long var3 = this.beginElement(LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT);
      if (var3 != -1L) {
         MemoryUtil.memPutFloat(var3, var1);
         MemoryUtil.memPutFloat(var3 + 4L, var2);
      }

      return BufferBuilder.class.cast(this);
   }

   @Override
   public VertexConsumer rusherhack$setDimensions(float var1, float var2) {
      long var3 = this.beginElement(DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT);
      if (var3 != -1L) {
         MemoryUtil.memPutFloat(var3, var1);
         MemoryUtil.memPutFloat(var3 + 4L, var2);
      }

      return BufferBuilder.class.cast(this);
   }
}
