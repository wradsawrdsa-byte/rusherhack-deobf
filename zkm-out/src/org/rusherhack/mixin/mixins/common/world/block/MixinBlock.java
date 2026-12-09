package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class MixinBlock {
   @Inject(method = "shouldRenderFace", getMainArm = @At("HEAD"), cancellable = true)
   private static void shouldRenderFace(BlockState var0, BlockState var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.shouldRenderBlockFace(var0, var3);
   }

   @Inject(method = "getFriction", getMainArm = @At("RETURN"), cancellable = true)
   private void getBlockFriction(CallbackInfoReturnable<Float> var1) {
      MixinHelper.getBlockFriction(Block.class.cast(this), var1);
   }

   @Inject(method = "getSpeedFactor", getMainArm = @At("RETURN"), cancellable = true)
   private void getBlockSpeedFactor(CallbackInfoReturnable<Float> var1) {
      MixinHelper.getBlockSpeedFactor(Block.class.cast(this), var1);
   }
}
