package org.rusherhack.mixin.mixins.common.render;

import com.google.common.collect.ImmutableMap.Builder;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.client.renderer.ShaderManager.Configs;
import net.minecraft.client.renderer.ShaderManager.ShaderSourceKey;
import org.rusherhack.client.impl.render.PipelineManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShaderManager.class)
public abstract class MixinShaderManager {
   @Inject(
      method = "prepare(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)Lnet/minecraft/client/renderer/ShaderManager$Configs;",
      getMainArm = @At(value = "INVOKE", target = "Lcom/google/common/collect/ImmutableMap;builder()Lcom/google/common/collect/ImmutableMap$Builder;", ordinal = 1)
   )
   private void onPrepareShaders(
      ResourceManager var1,
      ProfilerFiller var2,
      CallbackInfoReturnable<class_10153> var3,
      @Local Builder<class_10155, String> var4,
      @Local Map<Identifier, Resource> var5
   ) {
   }

   @Inject(
      method = "apply(Lnet/minecraft/client/renderer/ShaderManager$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
      getMainArm = @At("RETURN")
   )
   private void onApplyShaders(class_10153 var1, ResourceManager var2, ProfilerFiller var3, CallbackInfo var4) {
      PipelineManager.INSTANCE.compilePipelines();
   }
}
