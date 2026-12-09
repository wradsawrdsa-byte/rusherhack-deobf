/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  net.minecraft.class_327
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.rusherhack.mixin.mixins.common.client.gui;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_327;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets={"net.minecraft.client.gui.GuiGraphics$RenderingTextCollector"})
public class MixinRenderingTextCollector {
    @ModifyExpressionValue(method={"accept(Lnet/minecraft/client/gui/TextAlignment;IILnet/minecraft/client/gui/ActiveTextCollector$Parameters;Lnet/minecraft/util/FormattedCharSequence;)V"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;font:Lnet/minecraft/client/gui/Font;")})
    private class_327 modifyTextRendererFont(class_327 class_3272) {
        return MixinHelper.getChatFont(class_3272);
    }

    @ModifyExpressionValue(method={"acceptScrolling(Lnet/minecraft/network/chat/Component;IIIIILnet/minecraft/client/gui/ActiveTextCollector$Parameters;)V"}, at={@At(value="FIELD", target="Lnet/minecraft/client/Minecraft;font:Lnet/minecraft/client/gui/Font;")})
    private class_327 modifyScrollingTextRendererFont(class_327 class_3272) {
        return MixinHelper.getChatFont(class_3272);
    }
}

