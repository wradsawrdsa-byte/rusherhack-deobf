/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.class_10151
 *  net.minecraft.class_10151$class_10153
 *  net.minecraft.class_10151$class_10155
 *  net.minecraft.class_2960
 *  net.minecraft.class_3298
 *  net.minecraft.class_3300
 *  net.minecraft.class_3695
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render;

import com.google.common.collect.ImmutableMap;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import net.minecraft.class_10151;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_3695;
import org.rusherhack.client.impl.render.PipelineManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_10151.class})
public abstract class MixinShaderManager {
    @Inject(method={"prepare(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)Lnet/minecraft/client/renderer/ShaderManager$Configs;"}, at={@At(value="INVOKE", target="Lcom/google/common/collect/ImmutableMap;builder()Lcom/google/common/collect/ImmutableMap$Builder;", ordinal=1)})
    private void onPrepareShaders(class_3300 class_33002, class_3695 class_36952, CallbackInfoReturnable<class_10151.class_10153> callbackInfoReturnable, @Local ImmutableMap.Builder<class_10151.class_10155, String> builder, @Local Map<class_2960, class_3298> map) {
    }

    @Inject(method={"apply(Lnet/minecraft/client/renderer/ShaderManager$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V"}, at={@At(value="RETURN")})
    private void onApplyShaders(class_10151.class_10153 class_101532, class_3300 class_33002, class_3695 class_36952, CallbackInfo callbackInfo) {
        PipelineManager.INSTANCE.compilePipelines();
    }
}

