/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  net.minecraft.class_2561
 *  net.minecraft.class_303$class_7590
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_338
 *  net.minecraft.class_338$class_12233
 *  net.minecraft.class_7469
 *  net.minecraft.class_7591
 *  net.minecraft.class_9848
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyConstant
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package org.rusherhack.mixin.mixins.common.client.gui.component;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_2561;
import net.minecraft.class_303;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_7469;
import net.minecraft.class_7591;
import net.minecraft.class_9848;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={class_338.class})
public class MixinChatComponent {
    @ModifyConstant(method={"addMessageToDisplayQueue"}, constant={@Constant(intValue=100)}, require=0)
    private int modifyLineLimitSize1(int n) {
        return MixinHelper.getChatLineLimit(n);
    }

    @ModifyConstant(method={"addMessageToQueue"}, constant={@Constant(intValue=100)}, require=0)
    private int modifyLineLimitSize2(int n) {
        return MixinHelper.getChatLineLimit(n);
    }

    @ModifyConstant(method={"addRecentChat"}, constant={@Constant(intValue=100)}, require=0)
    private int modifyLineLimitSize3(int n) {
        return MixinHelper.getChatLineLimit(n);
    }

    @Inject(method={"clearMessages"}, at={@At(value="HEAD")}, cancellable=true, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void onClearMessages(boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.onClearChatMessages(callbackInfo, bl);
    }

    @WrapMethod(method={"render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V"})
    private void onRenderChat(class_332 class_3322, class_327 class_3272, int n, int n2, int n3, boolean bl, boolean bl2, Operation<Void> operation) {
        CallbackInfo callbackInfo = new CallbackInfo("", true);
        MixinHelper.onRenderChat(class_3322, n, n2, n3, -1, callbackInfo);
        if (callbackInfo.isCancelled()) {
            return;
        }
        operation.call(new Object[]{class_3322, class_3272, n, n2, n3, bl, bl2});
        MixinHelper.onRenderChat(class_3322, n, n2, n3, 1, callbackInfo);
    }

    @ModifyVariable(method={"render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V"}, at=@At(value="HEAD"), argsOnly=true)
    private class_327 modifyChatFont(class_327 class_3272) {
        return MixinHelper.getChatFont(class_3272);
    }

    @ModifyVariable(method={"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V"}, at=@At(value="HEAD"), argsOnly=true)
    private class_2561 preAddMessage(class_2561 class_25612) {
        return MixinHelper.onAddMessage(class_25612);
    }

    @Inject(method={"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/ChatComponent;logChatMessage(Lnet/minecraft/client/GuiMessage;)V", shift=At.Shift.BEFORE, ordinal=0)}, cancellable=true)
    private void preAddMessage2(class_2561 class_25612, class_7469 class_74692, class_7591 class_75912, CallbackInfo callbackInfo) {
        if (class_25612 == null) {
            callbackInfo.cancel();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Inject(method={"lambda$render$1"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private static void shouldRenderChatBackground(int n, int n2, class_338.class_12233 class_122332, int n3, float f, class_303.class_7590 class_75902, int n4, float f2, CallbackInfo callbackInfo) {
        class_332 class_3322 = MixinHelper.unwrapChatGraphics(class_122332);
        if (class_3322 == null) {
            return;
        }
        int n5 = n - n4 * n2;
        int n6 = n5 - n2;
        int n7 = class_9848.method_75607((float)(f2 * f));
        class_3322.method_51448().pushMatrix();
        try {
            Object[] objectArray = MixinHelper.shouldRenderChatBackground(class_75902, class_3322, -4, n6, n3 + 8, n5, n7);
            if (((Boolean)objectArray[0]).booleanValue()) {
                int[] nArray = (int[])objectArray[1];
                class_122332.method_75809(nArray[0], nArray[1], nArray[2], nArray[3], ((Integer)objectArray[2]).intValue());
            }
        }
        finally {
            class_3322.method_51448().popMatrix();
        }
        callbackInfo.cancel();
    }
}

