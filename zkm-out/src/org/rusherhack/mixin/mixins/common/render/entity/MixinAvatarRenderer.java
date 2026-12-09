package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class MixinAvatarRenderer {
   @Inject(method = "submitNameTag", getMainArm = @At("HEAD"), cancellable = true)
   private void preSubmitNametag(AvatarRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (var1.nameTag != null) {
         var1.nameTag = MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), var1.nameTag, var2, var3, var1.lightCoords, var5, -1);
      }
   }

   @Inject(method = "submitNameTag", getMainArm = @At("RETURN"), cancellable = true)
   private void postSubmitNametag(AvatarRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (var1.nameTag != null) {
         MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), var1.nameTag, var2, var3, var1.lightCoords, var5, 1);
      }
   }

   @Redirect(method = "extractFlightData", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;horizontalDistanceSqr()D"))
   private double getSpin(Vec3 var1) {
      return MixinHelper.shouldCancelElytraSpin() ? 0.0 : var1.horizontalDistanceSqr();
   }
}
