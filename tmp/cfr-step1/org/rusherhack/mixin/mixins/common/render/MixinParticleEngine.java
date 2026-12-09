/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_238
 *  net.minecraft.class_2394
 *  net.minecraft.class_638
 *  net.minecraft.class_702
 *  net.minecraft.class_703
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_238;
import net.minecraft.class_2394;
import net.minecraft.class_638;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_702.class})
public class MixinParticleEngine {
    @Shadow
    public class_638 field_3834;

    @Inject(method={"createParticle"}, at={@At(value="HEAD")}, cancellable=true)
    public void createParticle(class_2394 class_23942, double d2, double d3, double d4, double d5, double d6, double d7, CallbackInfoReturnable<class_703> callbackInfoReturnable) {
        MixinHelper.addParticle(class_23942, d2, d3, d4, callbackInfoReturnable);
    }

    @Inject(method={"add"}, at={@At(value="HEAD")}, cancellable=true)
    public void add(class_703 class_7032, CallbackInfo callbackInfo) {
        class_238 class_2383 = class_7032.method_3064();
        double d2 = class_2383.field_1320 - (class_2383.field_1320 - class_2383.field_1323) / 2.0;
        double d3 = class_2383.field_1324 - (class_2383.field_1324 - class_2383.field_1321) / 2.0;
        MixinHelper.addParticle(class_7032, d2, class_2383.field_1322, d3, callbackInfo);
    }
}

