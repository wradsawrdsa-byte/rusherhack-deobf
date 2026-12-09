package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4604;
import net.minecraft.class_746;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9922;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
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

@Mixin({class_761.class})
public abstract class MixinLevelRenderer {
   @Unique
   private static final boolean DEBUG_3D = System.getProperty("rusherhack.debug.render_3d", "false").equalsIgnoreCase("true");
   @Shadow
   @Final
   private class_9960 field_53081;

   @Shadow
   protected abstract void method_22979(class_4587 var1);

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;addLateDebugPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/renderer/state/CameraRenderState;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      )}
   )
   private void postRenderLevel(
      class_9922 var1,
      class_9779 var2,
      boolean var3,
      class_4184 var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11,
      @Local class_4604 var12,
      @Local class_9909 var13
   ) {
      MixinHelper.updateMatrices(var4, var5, var6, var7, var12);
      if (!DEBUG_3D) {
         class_9916 var14 = var13.method_61911("rusherhack_3d");
         this.field_53081.field_53091 = var14.method_61933(this.field_53081.field_53091);
         class_9925 var15 = this.field_53081.field_53091;
         var14.method_61929(() -> {
            class_4587 var2x = new class_4587();
            MixinHelper.onRender3D(var2x, var2.method_60637(false), 0);
            this.method_22979(var2x);
         });
      }
   }

   @WrapOperation(
      method = {"extractVisibleEntities"},
      constant = {@Constant(
         classValue = class_746.class
      )},
      require = 0
   )
   private boolean isCameraEntityInstanceOfLocalPlayer(Object var1, Operation<Boolean> var2) {
      return (Boolean)var2.call(new Object[]{MixinHelper.getCameraEntity(var1)});
   }

   @ModifyExpressionValue(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isSpectator()Z"
      )}
   )
   private boolean isSpectator(boolean var1) {
      return MixinHelper.isSpectator(var1);
   }
}
