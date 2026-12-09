package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public class MixinBlockItem {
   @Inject(method = "placeBlock", getMainArm = @At("HEAD"), cancellable = true)
   private void onPlaceBlock(BlockPlaceContext var1, BlockState var2, CallbackInfoReturnable<Boolean> var3) {
      MixinHelper.onPlaceBlock(var1, var2, var3);
   }
}
