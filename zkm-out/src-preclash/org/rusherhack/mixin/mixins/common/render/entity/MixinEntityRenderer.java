package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public class MixinEntityRenderer<T extends Entity, S extends EntityRenderState> {
   @Inject(method = "submitNameTag", getMainArm = @At("HEAD"), cancellable = true)
   private void preSubmitNametag(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (var1.nameTag != null) {
         var1.nameTag = MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), var1.nameTag, var2, var3, var1.lightCoords, var5, -1);
      }
   }

   @Inject(method = "submitNameTag", getMainArm = @At("RETURN"), cancellable = true)
   private void postSubmitNametag(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (var1.nameTag != null) {
         MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), var1.nameTag, var2, var3, var1.lightCoords, var5, 1);
      }
   }

   @Inject(method = "shouldShowName", getMainArm = @At("RETURN"), cancellable = true)
   private void shouldShowName(T var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      MixinHelper.shouldShowEntityNametag(var1, var4);
   }

   @Inject(
      method = "createRenderState(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;",
      getMainArm = @At("RETURN")
   )
   private void extractRenderState(T var1, float var2, CallbackInfoReturnable<EntityRenderState> var3) {
      MixinHelper.onRenderEntityState(var1, var2, var3);
   }
}
