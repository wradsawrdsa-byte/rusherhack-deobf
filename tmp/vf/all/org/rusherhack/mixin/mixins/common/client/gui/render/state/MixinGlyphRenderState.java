package org.rusherhack.mixin.mixins.common.client.gui.render.state;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_11231;
import net.minecraft.class_11243;
import net.minecraft.class_11767;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_11243.class})
public abstract class MixinGlyphRenderState {
   @Shadow
   public abstract class_11767 comp_4637();

   @Inject(
      method = {"textureSetup"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void textureSetup(CallbackInfoReturnable<class_11231> var1) {
      GpuTextureView var3 = this.comp_4637().comp_4629();

      String var2;
      try {
         var2 = var3.texture().getLabel();
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }

      if (var2 != null && var2.startsWith("rusherhack:custom_font/")) {
         var1.setReturnValue(class_11231.method_70902(this.comp_4637().comp_4629(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)));
      }
   }
}
