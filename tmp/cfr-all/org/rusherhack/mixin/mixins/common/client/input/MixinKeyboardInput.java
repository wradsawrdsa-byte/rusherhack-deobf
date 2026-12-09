/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  net.minecraft.class_304
 *  net.minecraft.class_315
 *  net.minecraft.class_743
 *  net.minecraft.class_744
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.rusherhack.mixin.mixins.common.client.input;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_304;
import net.minecraft.class_315;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={class_743.class})
public class MixinKeyboardInput {
    @Shadow
    @Final
    private class_315 field_3902;

    @WrapMethod(method={"tick"})
    private void tick(Operation<Void> operation) {
        class_304 class_3042 = this.field_3902.field_1894;
        class_304 class_3043 = this.field_3902.field_1881;
        class_304 class_3044 = this.field_3902.field_1913;
        class_304 class_3045 = this.field_3902.field_1849;
        class_304 class_3046 = this.field_3902.field_1903;
        class_304 class_3047 = this.field_3902.field_1832;
        boolean bl = class_3042.method_1434();
        boolean bl2 = class_3043.method_1434();
        boolean bl3 = class_3044.method_1434();
        boolean bl4 = class_3045.method_1434();
        boolean bl5 = class_3046.method_1434();
        boolean bl6 = class_3047.method_1434();
        MixinHelper.onInputTick((class_744)class_743.class.cast(this), 0);
        operation.call(new Object[0]);
        if (class_3042.method_1434() != bl) {
            class_3042.method_23481(bl);
        }
        if (class_3043.method_1434() != bl2) {
            class_3043.method_23481(bl2);
        }
        if (class_3044.method_1434() != bl3) {
            class_3044.method_23481(bl3);
        }
        if (class_3045.method_1434() != bl4) {
            class_3045.method_23481(bl4);
        }
        if (class_3046.method_1434() != bl5) {
            class_3046.method_23481(bl5);
        }
        if (class_3047.method_1434() != bl6) {
            class_3047.method_23481(bl6);
        }
    }
}

