package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_7285;
import net.minecraft.class_758;
import net.minecraft.class_9779;
import net.minecraft.class_758.class_4596;
import org.joml.Vector4f;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_758.class},
   priority = 500
)
public class MixinFogRenderer {
   @Inject(
      method = {"setupFog"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
      )}
   )
   private void modifyFogDataBeforeSodium(
      class_4184 var1,
      int var2,
      class_9779 var3,
      float var4,
      class_638 var5,
      CallbackInfoReturnable<Vector4f> var6,
      @Local class_7285 var7,
      @Local Vector4f var8
   ) {
      EventRenderFog var9 = MixinHelper.onSetupFog(
         class_4596.field_60102,
         var8.x,
         var8.y,
         var8.z,
         var8.w,
         var7.field_60582,
         var7.field_60584,
         var7.field_60583,
         var7.field_60585,
         var7.field_60099,
         var7.field_60100
      );
      var8.set(var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha());
      var7.field_60582 = var9.getEnvironmentalStart();
      var7.field_60584 = var9.getEnvironmentalEnd();
      var7.field_60583 = var9.getRenderDistanceStart();
      var7.field_60585 = var9.getRenderDistanceEnd();
      var7.field_60099 = var9.getSkyEnd();
      var7.field_60100 = var9.getCloudEnd();
   }
}
