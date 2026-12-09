/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.systems.CommandEncoder
 *  com.mojang.blaze3d.textures.GpuTexture
 *  net.minecraft.class_1011
 *  net.minecraft.class_318
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTexture;
import java.util.function.Consumer;
import net.minecraft.class_1011;
import net.minecraft.class_318;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_318.class}, priority=1001)
public class MixinScreenshot {
    @Inject(method={"lambda$takeScreenshot$4"}, at={@At(value="INVOKE", target="Ljava/util/function/Consumer;accept(Ljava/lang/Object;)V", shift=At.Shift.BEFORE)}, cancellable=true, require=0)
    private static void preScreenshot(CommandEncoder commandEncoder, GpuBuffer gpuBuffer, int n, int n2, int n3, GpuTexture gpuTexture, Consumer consumer, CallbackInfo callbackInfo, @Local class_1011 class_10112) {
        MixinHelper.onScreenshot(class_10112, callbackInfo);
    }
}

