package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_1921;
import org.joml.Vector4fc;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_1921.class})
public abstract class MixinRenderType {
   @Shadow
   @Final
   protected String field_64011;

   @ModifyArg(
      method = {"draw"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/DynamicUniforms;writeTransform(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      ),
      index = 1
   )
   private Vector4fc modifyColorModulator(Vector4fc var1) {
      return MixinHelper.getGlintColorModulator(var1, this.field_64011);
   }
}
