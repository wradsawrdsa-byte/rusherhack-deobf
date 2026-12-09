package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockStateBase.class)
public abstract class MixinBlockBehaviorState$BlockStateBase {
   @Inject(method = "getShadeBrightness", getMainArm = @At("HEAD"), cancellable = true)
   private void getShadeBrightness(BlockGetter var1, BlockPos var2, CallbackInfoReturnable<Float> var3) {
      MixinHelper.getBlockShadeBrightness(var3);
   }

   @Inject(method = "canOcclude", getMainArm = @At("HEAD"), cancellable = true)
   private void canOcclude(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.canOccludeBlock(var1);
   }

   @Shadow
   public abstract BlockState asState();

   @Inject(
      method = "getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;",
      getMainArm = @At("RETURN"),
      cancellable = true
   )
   private void getBlockCollisionShape(BlockGetter var1, BlockPos var2, CollisionContext var3, CallbackInfoReturnable<VoxelShape> var4) {
      MixinHelper.getBlockCollisionShape(var2, this.asState(), var3, var4);
   }
}
