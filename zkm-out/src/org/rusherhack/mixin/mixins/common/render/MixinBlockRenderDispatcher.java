package org.rusherhack.mixin.mixins.common.render;

import java.util.List;
import net.minecraft.client.renderer.block.model.BlockModelPart;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockRenderDispatcher.class)
public class MixinBlockRenderDispatcher {
   @Inject(method = "renderBatched", getMainArm = @At("HEAD"), cancellable = true)
   private void renderBatched(
      BlockState var1, BlockPos var2, BlockAndTintGetter var3, PoseStack var4, VertexConsumer var5, boolean var6, List<BlockModelPart> var7, CallbackInfo var8
   ) {
      MixinHelper.onRenderBlock(var1, var8);
   }

   @Inject(method = "renderLiquid", getMainArm = @At("HEAD"), cancellable = true)
   private void renderLiquid(BlockPos var1, BlockAndTintGetter var2, VertexConsumer var3, BlockState var4, FluidState var5, CallbackInfo var6) {
      MixinHelper.onRenderBlock(var4, var6);
   }
}
