package org.rusherhack.mixin.mixins.common.world.block;

import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_4971;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4971.class})
public abstract class MixinBlockBehaviorState$BlockStateBase {
   @Inject(
      method = {"getShadeBrightness"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getShadeBrightness(class_1922 var1, class_2338 var2, CallbackInfoReturnable<Float> var3) {
      MixinHelper.getBlockShadeBrightness(var3);
   }

   @Inject(
      method = {"canOcclude"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void canOcclude(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.canOccludeBlock(var1);
   }

   @Shadow
   protected abstract class_2680 method_26233();

   @Inject(
      method = {"getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getBlockCollisionShape(class_1922 var1, class_2338 var2, class_3726 var3, CallbackInfoReturnable<class_265> var4) {
      MixinHelper.getBlockCollisionShape(var2, this.method_26233(), var3, var4);
   }
}
