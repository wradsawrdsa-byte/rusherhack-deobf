package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.state.SkyRenderState;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.world.level.dimension.DimensionType.class_12326;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyRenderer.class)
public class MixinSkyRenderer {
   @Inject(
      method = "extractRenderState",
      getMainArm = @At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/SkyRenderState;skybox:Lnet/minecraft/world/level/dimension/DimensionType$Skybox;",
         opcode = 181,
         shift = Shift.AFTER
      )
   )
   private void extractRenderState(ClientLevel var1, float var2, Camera var3, SkyRenderState var4, CallbackInfo var5) {
      if (MixinHelper.shouldUseCustomSky()) {
         var4.skybox = class_12326.OVERWORLD;
      }
   }
}
