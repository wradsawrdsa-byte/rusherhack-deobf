package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.class_827;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_827.class})
public interface MixinBlockEntityRenderer {
   @ModifyReturnValue(
      method = {"getViewDistance"},
      at = {@At("RETURN")}
   )
   private int modifyViewDistance(int var1) {
      return MixinHelper.getBlockEntityViewDistance(var1);
   }

   @ModifyReturnValue(
      method = {"shouldRenderOffScreen"},
      at = {@At("RETURN")}
   )
   private boolean thankYouMojang(boolean var1) {
      return true;
   }
}
