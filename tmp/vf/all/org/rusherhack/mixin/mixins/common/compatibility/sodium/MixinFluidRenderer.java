package org.rusherhack.mixin.mixins.common.compatibility.sodium;

import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers;
import net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.TranslucentGeometryCollector;
import net.caffeinemc.mods.sodium.client.world.LevelSlice;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.fabric.render.FluidRendererImpl"},
   remap = false
)
public class MixinFluidRenderer {
   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void render(
      LevelSlice var1,
      class_2680 var2,
      class_3610 var3,
      class_2338 var4,
      class_2338 var5,
      TranslucentGeometryCollector var6,
      ChunkBuildBuffers var7,
      CallbackInfo var8
   ) {
      MixinHelper.onRenderBlock(var2, var8);
   }
}
