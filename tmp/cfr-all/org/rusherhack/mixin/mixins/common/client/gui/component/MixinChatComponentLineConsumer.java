/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.class_303$class_7590
 *  net.minecraft.class_310
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_338$class_12233
 *  net.minecraft.class_5481
 *  net.minecraft.class_9848
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.rusherhack.mixin.mixins.common.client.gui.component;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_303;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_5481;
import net.minecraft.class_9848;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets={"net.minecraft.client.gui.components.ChatComponent$1"})
public abstract class MixinChatComponentLineConsumer {
    @Shadow
    @Final
    public class_338.class_12233 field_63870;

    @WrapMethod(method={"accept"})
    private void onRenderChatLine(class_303.class_7590 class_75902, int n, float f, Operation<Void> operation) {
        class_332 class_3322 = MixinHelper.unwrapChatGraphics(this.field_63870);
        if (class_3322 != null) {
            class_3322.method_51448().pushMatrix();
        }
        operation.call(new Object[]{class_75902, n, Float.valueOf(f)});
        if (class_3322 != null) {
            class_3322.method_51448().popMatrix();
        }
    }

    @WrapOperation(method={"accept(Lnet/minecraft/client/GuiMessage$Line;IF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;handleMessage(IFLnet/minecraft/util/FormattedCharSequence;)Z")})
    private boolean shouldDrawString(class_338.class_12233 class_122332, int n, float f, class_5481 class_54812, Operation<Boolean> operation, class_303.class_7590 class_75902) {
        int n2;
        class_332 class_3322 = MixinHelper.unwrapChatGraphics(class_122332);
        if (class_3322 == null) {
            return (Boolean)operation.call(new Object[]{class_122332, n, Float.valueOf(f), class_54812});
        }
        class_327 class_3272 = MixinHelper.getChatFont(class_310.method_1551().field_1772);
        if (!MixinHelper.shouldRenderString(class_122332, class_3322, class_3272, class_54812, 0, n, n2 = class_9848.method_71346((float)f, (int)-1), class_75902)) {
            return false;
        }
        return (Boolean)operation.call(new Object[]{class_122332, n, Float.valueOf(f), class_54812});
    }
}

