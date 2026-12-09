package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderTypes.class)
public class MixinRenderTypes {
   @Inject(method = "armorEntityGlint", getMainArm = @At("HEAD"), cancellable = true)
   private static void armorEntityGlint(CallbackInfoReturnable<RenderType> var0) {
      if (MixinHelper.shouldUseStrongGlint()) {
         var0.setReturnValue(RenderTypes.entityGlint());
      }
   }
}
