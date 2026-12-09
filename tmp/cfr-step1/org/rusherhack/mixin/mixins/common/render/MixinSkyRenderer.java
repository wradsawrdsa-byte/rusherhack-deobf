/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_12076
 *  net.minecraft.class_2874$class_12326
 *  net.minecraft.class_4184
 *  net.minecraft.class_638
 *  net.minecraft.class_9975
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_12076;
import net.minecraft.class_2874;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_9975;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_9975.class})
public class MixinSkyRenderer {
    @Inject(method={"extractRenderState"}, at={@At(value="FIELD", target="Lnet/minecraft/client/renderer/state/SkyRenderState;skybox:Lnet/minecraft/world/level/dimension/DimensionType$Skybox;", opcode=181, shift=At.Shift.AFTER)})
    private void extractRenderState(class_638 class_6382, float f, class_4184 class_41842, class_12076 class_120762, CallbackInfo callbackInfo) {
        if (MixinHelper.shouldUseCustomSky()) {
            class_120762.field_64464 = class_2874.class_12326.field_64386;
        }
    }
}

