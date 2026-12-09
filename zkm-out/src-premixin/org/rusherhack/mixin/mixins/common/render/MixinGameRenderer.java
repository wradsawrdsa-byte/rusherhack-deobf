package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.DeltaTracker;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   @Final
   private Camera mainCamera;
   @Shadow
   @Final
   private LightTexture lightTexture;

   @Inject(method = "pick(F)V", getMainArm = @At("RETURN"))
   private void updateHitResult(float var1, CallbackInfo var2) {
      MixinHelper.onUpdateHitResult(var1);
   }

   @Redirect(
      method = "pick(F)V",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getCameraEntity()Lnet/minecraft/world/entity/Entity;"),
      require = 0
   )
   private Entity getCameraEntity(Minecraft var1) {
      return MixinHelper.getCameraEntityForPick(var1);
   }

   @Inject(
      method = "render",
      getMainArm = @At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;level:Lnet/minecraft/client/multiplayer/ClientLevel;",
         ordinal = 3,
         shift = Shift.BEFORE
      )
   )
   private void onPreRender2D(DeltaTracker var1, boolean var2, CallbackInfo var3, @Local GuiGraphics var4) {
      MixinHelper.onRender2D(var4, var1.getGameTimeDeltaPartialTick(false), -1);
   }

   @Inject(
      method = "render",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
         shift = Shift.BEFORE
      )
   )
   private void onPostRender2D(DeltaTracker var1, boolean var2, CallbackInfo var3, @Local GuiGraphics var4) {
      MixinHelper.onRender2D(var4, var1.getGameTimeDeltaPartialTick(false), 1);
   }

   @WrapOperation(
      method = "updateCamera",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;ZZF)V")
   )
   private void onCameraSetup(Camera var1, Level var2, Entity var3, boolean var4, boolean var5, float var6, Operation<Void> var7) {
      MixinHelper.onCameraSetup(this.mainCamera, this.minecraft.getCameraEntity(), -1);
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      MixinHelper.onCameraSetup(this.mainCamera, this.minecraft.getCameraEntity(), 1);
   }

   @Inject(method = "getFov", getMainArm = @At("RETURN"), cancellable = true)
   private void getFov(Camera var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      MixinHelper.getCameraFov(var1, var2, var3, var4);
   }

   @Inject(method = "bobHurt", getMainArm = @At("HEAD"), cancellable = true)
   private void bobHurt(PoseStack var1, float var2, CallbackInfo var3) {
      MixinHelper.onViewTransform(var3, 2);
   }

   @Inject(method = "bobView", getMainArm = @At("HEAD"), cancellable = true)
   private void bobView(PoseStack var1, float var2, CallbackInfo var3) {
      MixinHelper.onViewTransform(var3, 1);
   }

   @Inject(method = "render", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline()V", shift = Shift.BEFORE))
   private void postRender3D(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      MixinHelper.onRender3D(new PoseStack(), var1.getGameTimeDeltaPartialTick(false), 1);
   }

   @WrapMethod(method = "renderLevel")
   private void onRenderLevel(DeltaTracker var1, Operation<Void> var2) {
      MixinHelper.onRenderLevel(var1, this.lightTexture, var2);
   }
}
