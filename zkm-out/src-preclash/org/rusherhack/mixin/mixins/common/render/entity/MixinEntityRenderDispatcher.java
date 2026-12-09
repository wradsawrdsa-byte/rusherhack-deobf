package org.rusherhack.mixin.mixins.common.render.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import org.rusherhack.mixin.MixinHelper;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class MixinEntityRenderDispatcher<E extends Entity, S extends EntityRenderState> {
   @Inject(method = "extractEntity", getMainArm = @At("RETURN"))
   private void extractEntity(E var1, float var2, CallbackInfoReturnable<EntityRenderState> var3) {
      MixinHelper.setEntityRenderStateEntity((EntityRenderState)var3.getReturnValue(), var1, var2);
   }

   @Inject(method = "submit", getMainArm = @At("HEAD"), cancellable = true)
   private void preSubmit(EntityRenderState var1, CameraRenderState var2, double var3, double var5, double var7, PoseStack var9, SubmitNodeCollector var10, CallbackInfo var11) {
      Entity var12 = MixinHelper.getEntityRenderStateEntity(var1);
      if (var12 != null) {
         boolean var13 = MixinHelper.onRenderEntity(var12, var1, var3, var5, var7, var9, var10, var11, -1);
         if (var1 instanceof ExtEntityRenderState var14) {
            var14.rusherhack$setShouldRenderModel(var13);
         }
      }
   }

   @Inject(method = "submit", getMainArm = @At("RETURN"))
   private void postSubmit(EntityRenderState var1, CameraRenderState var2, double var3, double var5, double var7, PoseStack var9, SubmitNodeCollector var10, CallbackInfo var11) {
      Entity var12 = MixinHelper.getEntityRenderStateEntity(var1);
      if (var12 != null) {
         MixinHelper.onRenderEntity(var12, var1, var3, var5, var7, var9, var10, var11, 1);
      }
   }

   @WrapOperation(
      method = "submit",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderer;submit(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"
      )
   )
   private void submit(EntityRenderer<?, ?> var1, EntityRenderState var2, PoseStack var3, SubmitNodeCollector var4, CameraRenderState var5, Operation<Void> var6) {
      Entity var7 = MixinHelper.getEntityRenderStateEntity(var2);
      if (var7 == null) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         SubmitNodeCollector var8 = MixinHelper.onRenderEntityMain(var7, var2, var3, var4);
         if (!(var2 instanceof ExtEntityRenderState var9 && !var9.rusherhack$shouldRenderModel())) {
            var6.call(new Object[]{var1, var2, var3, var8, var5});
         }
      }
   }
}
