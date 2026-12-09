package org.rusherhack.mixin.mixins.common.compatibility.sodium;

import net.minecraft.class_1087;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer"},
   remap = false
)
public class MixinBlockRenderer {
   @Inject(
      method = {"renderModel"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void renderModel(class_1087 var1, class_2680 var2, class_2338 var3, class_2338 var4, CallbackInfo var5) {
      MixinHelper.onRenderBlock(var2, var5);
   }
}
