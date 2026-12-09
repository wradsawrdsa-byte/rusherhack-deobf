package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockEntityRenderer.class)
public interface MixinBlockEntityRenderer {
   @ModifyReturnValue(method = "getViewDistance", getMainArm = @At("RETURN"))
   private int modifyViewDistance(int var1) {
      return MixinHelper.getBlockEntityViewDistance(var1);
   }

   @ModifyReturnValue(method = "shouldRenderOffScreen", getMainArm = @At("RETURN"))
   private boolean thankYouMojang(boolean var1) {
      return true;
   }
}
