package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityRenderDispatcher.class)
public class MixinBlockEntityRenderDispatcher {
   @Inject(method = "tryExtractRenderState", getMainArm = @At("RETURN"))
   private <E extends BlockEntity, S extends BlockEntityRenderState> void tryExtractRenderState(
      E var1, float var2, @Nullable class_11792 var3, CallbackInfoReturnable<S> var4
   ) {
      if (var4.getReturnValue() != null) {
         MixinHelper.setBlockEntityRenderStateBlockEntity((BlockEntityRenderState)var4.getReturnValue(), var1, var2);
      }
   }

   @WrapMethod(method = "submit")
   private void onSubmit(BlockEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, Operation<Void> var5) {
      BlockEntity var6 = MixinHelper.getBlockEntityRenderStateBlockEntity(var1);
      if (var6 == null) {
         var5.call(new Object[]{var1, var2, var3, var4});
      } else {
         EventRenderBlockEntity var7 = MixinHelper.onRenderBlockEntity(var6, var1, var2, var3, -1);
         if (!var7.isCancelled()) {
            EventRenderBlockEntity var8 = MixinHelper.onRenderBlockEntity(var6, var1, var2, var3, 0);
            if (!var8.isCancelled()) {
               var5.call(new Object[]{var1, var2, var8.getNodeCollector() != null ? var8.getNodeCollector() : var3, var4});
               MixinHelper.onRenderBlockEntity(var6, var1, var2, var3, 1);
            }
         }
      }
   }
}
