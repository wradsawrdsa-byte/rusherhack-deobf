package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.DeltaTracker;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.framegraph.FramePass;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.resource.ResourceHandle;
import net.minecraft.client.renderer.LevelTargetBundle;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class MixinLevelRenderer {
   @Unique
   private static final boolean DEBUG_3D = System.getProperty("rusherhack.debug.render_3d", "false").equalsIgnoreCase("true");
   @Shadow
   @Final
   private LevelTargetBundle targets;

   @Shadow
   public abstract void checkPoseStack(PoseStack var1);

   @Inject(
      method = "renderLevel",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;addLateDebugPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/renderer/state/CameraRenderState;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      )
   )
   private void postRenderLevel(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11,
      @Local Frustum var12,
      @Local FrameGraphBuilder var13
   ) {
      MixinHelper.updateMatrices(var4, var5, var6, var7, var12);
      if (!DEBUG_3D) {
         FramePass var14 = var13.addPass("rusherhack_3d");
         this.targets.main = var14.readsAndWrites(this.targets.main);
         ResourceHandle var15 = this.targets.main;
         DeltaTracker var17 = var2;
         MixinLevelRenderer var16 = this;
         var14.executes(() -> {
            PoseStack var2x = new PoseStack();
            MixinHelper.onRender3D(var2x, var17.getGameTimeDeltaPartialTick(false), 0);
            this.checkPoseStack(var2x);
         });
      }
   }

   @WrapOperation(method = "extractVisibleEntities", constant = @Constant(classValue = LocalPlayer.class), require = 0)
   private boolean isCameraEntityInstanceOfLocalPlayer(Object var1, Operation<Boolean> var2) {
      return (Boolean)var2.call(new Object[]{MixinHelper.getCameraEntity(var1)});
   }

   @ModifyExpressionValue(method = "renderLevel", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isSpectator()Z"))
   private boolean isSpectator(boolean var1) {
      return MixinHelper.isSpectator(var1);
   }
}
