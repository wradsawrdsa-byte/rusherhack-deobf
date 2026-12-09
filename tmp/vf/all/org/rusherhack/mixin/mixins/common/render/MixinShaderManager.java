package org.rusherhack.mixin.mixins.common.render;

import com.google.common.collect.ImmutableMap.Builder;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import net.minecraft.class_10151;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_3695;
import net.minecraft.class_10151.class_10153;
import net.minecraft.class_10151.class_10155;
import org.rusherhack.client.impl.render.PipelineManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_10151.class})
public abstract class MixinShaderManager {
   @Inject(
      method = {"prepare(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)Lnet/minecraft/client/renderer/ShaderManager$Configs;"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/google/common/collect/ImmutableMap;builder()Lcom/google/common/collect/ImmutableMap$Builder;",
         ordinal = 1
      )}
   )
   private void onPrepareShaders(
      class_3300 var1,
      class_3695 var2,
      CallbackInfoReturnable<class_10153> var3,
      @Local Builder<class_10155, String> var4,
      @Local Map<class_2960, class_3298> var5
   ) {
   }

   @Inject(
      method = {"apply(Lnet/minecraft/client/renderer/ShaderManager$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V"},
      at = {@At("RETURN")}
   )
   private void onApplyShaders(class_10153 var1, class_3300 var2, class_3695 var3, CallbackInfo var4) {
      PipelineManager.INSTANCE.compilePipelines();
   }
}
