package org.rusherhack.mixin.mixins.common.render.blaze3d;

import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.class_287;
import net.minecraft.class_4588;
import org.lwjgl.system.MemoryUtil;
import org.rusherhack.mixin.duck.ExtBufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_287.class})
public abstract class MixinBufferBuilder implements ExtBufferBuilder {
   @Shadow
   private static void method_60797(long var0, int var2) {
   }

   @Shadow
   protected abstract long method_60798(VertexFormatElement var1);

   @Override
   public class_4588 rusherhack$setRadius(float var1) {
      long var2 = this.method_60798(RADIUS_VERTEX_ATTRIBUTE_ELEMENT);
      if (var2 != -1L) {
         MemoryUtil.memPutFloat(var2, var1);
      }

      return (class_4588)class_287.class.cast(this);
   }

   @Override
   public class_4588 rusherhack$setOutlineColor(int var1) {
      long var2 = this.method_60798(OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT);
      if (var2 != -1L) {
         method_60797(var2, var1);
      }

      return (class_4588)class_287.class.cast(this);
   }

   @Override
   public class_4588 rusherhack$setLocalCoord(float var1, float var2) {
      long var3 = this.method_60798(LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT);
      if (var3 != -1L) {
         MemoryUtil.memPutFloat(var3, var1);
         MemoryUtil.memPutFloat(var3 + 4L, var2);
      }

      return (class_4588)class_287.class.cast(this);
   }

   @Override
   public class_4588 rusherhack$setDimensions(float var1, float var2) {
      long var3 = this.method_60798(DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT);
      if (var3 != -1L) {
         MemoryUtil.memPutFloat(var3, var1);
         MemoryUtil.memPutFloat(var3 + 4L, var2);
      }

      return (class_4588)class_287.class.cast(this);
   }
}
