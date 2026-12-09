package org.rusherhack.mixin.mixins.common.world;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public class MixinLevel {
   @Inject(
      method = {"getRainLevel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getRainLevel(float var1, CallbackInfoReturnable<Float> var2) {
      MixinHelper.getWeatherLevel(var2, 0);
   }

   @Inject(
      method = {"getThunderLevel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getThunderLevel(float var1, CallbackInfoReturnable<Float> var2) {
      MixinHelper.getWeatherLevel(var2, 1);
   }

   @Inject(
      method = {"setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preBlockChange(class_2338 var1, class_2680 var2, int var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      MixinHelper.onBlockChange(var1, var2, var3, var5, -1);
   }

   @Inject(
      method = {"setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void postBlockChange(class_2338 var1, class_2680 var2, int var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      MixinHelper.onBlockChange(var1, var2, var3, var5, 1);
   }
}
