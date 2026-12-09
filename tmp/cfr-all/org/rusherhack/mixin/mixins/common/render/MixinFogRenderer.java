/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.class_4184
 *  net.minecraft.class_638
 *  net.minecraft.class_7285
 *  net.minecraft.class_758
 *  net.minecraft.class_758$class_4596
 *  net.minecraft.class_9779
 *  org.joml.Vector4f
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_7285;
import net.minecraft.class_758;
import net.minecraft.class_9779;
import org.joml.Vector4f;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_758.class}, priority=500)
public class MixinFogRenderer {
    @Inject(method={"setupFog"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V")})
    private void modifyFogDataBeforeSodium(class_4184 class_41842, int n, class_9779 class_97792, float f, class_638 class_6382, CallbackInfoReturnable<Vector4f> callbackInfoReturnable, @Local class_7285 class_72852, @Local Vector4f vector4f) {
        EventRenderFog eventRenderFog = MixinHelper.onSetupFog(class_758.class_4596.field_60102, vector4f.x, vector4f.y, vector4f.z, vector4f.w, class_72852.field_60582, class_72852.field_60584, class_72852.field_60583, class_72852.field_60585, class_72852.field_60099, class_72852.field_60100);
        vector4f.set(eventRenderFog.getRed(), eventRenderFog.getGreen(), eventRenderFog.getBlue(), eventRenderFog.getAlpha());
        class_72852.field_60582 = eventRenderFog.getEnvironmentalStart();
        class_72852.field_60584 = eventRenderFog.getEnvironmentalEnd();
        class_72852.field_60583 = eventRenderFog.getRenderDistanceStart();
        class_72852.field_60585 = eventRenderFog.getRenderDistanceEnd();
        class_72852.field_60099 = eventRenderFog.getSkyEnd();
        class_72852.field_60100 = eventRenderFog.getCloudEnd();
    }
}

