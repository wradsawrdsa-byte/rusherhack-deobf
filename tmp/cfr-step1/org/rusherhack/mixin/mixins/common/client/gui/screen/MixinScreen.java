/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  net.minecraft.class_11908
 *  net.minecraft.class_332
 *  net.minecraft.class_4068
 *  net.minecraft.class_437
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.client.gui.screen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import java.util.List;
import net.minecraft.class_11908;
import net.minecraft.class_332;
import net.minecraft.class_4068;
import net.minecraft.class_437;
import net.minecraft.class_746;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_437.class})
public class MixinScreen {
    @Shadow
    @Final
    private List<class_4068> field_33816;

    @Inject(method={"keyPressed"}, at={@At(value="INVOKE_ASSIGN", target="Lnet/minecraft/client/gui/screens/Screen;createArrowEvent(Lnet/minecraft/client/gui/navigation/ScreenDirection;)Lnet/minecraft/client/gui/navigation/FocusNavigationEvent$ArrowNavigation;")}, cancellable=true)
    private void preStupidArrowKeyShit(class_11908 class_119082, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        MixinHelper.preStupidArrowKeyShitInScreens(callbackInfoReturnable);
    }

    @Inject(method={"init(II)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;init()V", shift=At.Shift.BEFORE)})
    private void preScreenFirstInit(int n, int n2, CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((class_437)class_437.class.cast(this), this.field_33816, -1, false);
    }

    @Inject(method={"init(II)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;init()V", shift=At.Shift.AFTER)})
    private void postScreenFirstInit(int n, int n2, CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((class_437)class_437.class.cast(this), this.field_33816, 1, false);
    }

    @Inject(method={"init(II)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;repositionElements()V", shift=At.Shift.BEFORE)})
    private void preRepositionElements1(int n, int n2, CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((class_437)class_437.class.cast(this), this.field_33816, -1, true);
    }

    @Inject(method={"init(II)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;repositionElements()V", shift=At.Shift.AFTER)})
    private void postRepositionElements1(int n, int n2, CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((class_437)class_437.class.cast(this), this.field_33816, 1, true);
    }

    @Inject(method={"resize"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;repositionElements()V", shift=At.Shift.BEFORE)})
    private void preRepositionElements2(CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((class_437)class_437.class.cast(this), this.field_33816, -1, true);
    }

    @Inject(method={"resize"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;repositionElements()V", shift=At.Shift.AFTER)})
    private void postRepositionElements2(CallbackInfo callbackInfo) {
        MixinHelper.onScreenInit((class_437)class_437.class.cast(this), this.field_33816, 1, true);
    }

    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderScreen(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        CallbackInfoReturnable callbackInfoReturnable = new CallbackInfoReturnable("mouseX", true, n);
        CallbackInfoReturnable callbackInfoReturnable2 = new CallbackInfoReturnable("mouseY", true, n2);
        if (!MixinHelper.onRenderScreen((class_437)class_437.class.cast(this), class_3322, (CallbackInfoReturnable<Integer>)callbackInfoReturnable, (CallbackInfoReturnable<Integer>)callbackInfoReturnable2, f, 0)) {
            callbackInfo.cancel();
        }
    }

    @WrapMethod(method={"renderWithTooltipAndSubtitles"})
    private void onRenderScreenWithTooltip(class_332 class_3322, int n, int n2, float f, Operation<Void> operation) {
        CallbackInfoReturnable callbackInfoReturnable = new CallbackInfoReturnable("mouseX", true, n);
        CallbackInfoReturnable callbackInfoReturnable2 = new CallbackInfoReturnable("mouseY", true, n2);
        if (MixinHelper.onRenderScreen((class_437)class_437.class.cast(this), class_3322, (CallbackInfoReturnable<Integer>)callbackInfoReturnable, (CallbackInfoReturnable<Integer>)callbackInfoReturnable2, f, -1)) {
            operation.call(new Object[]{class_3322, callbackInfoReturnable.getReturnValueI(), callbackInfoReturnable2.getReturnValueI(), Float.valueOf(f)});
            MixinHelper.onRenderScreen((class_437)class_437.class.cast(this), class_3322, (CallbackInfoReturnable<Integer>)callbackInfoReturnable, (CallbackInfoReturnable<Integer>)callbackInfoReturnable2, f, 1);
        }
    }

    @Inject(method={"renderBackground"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/Screen;renderBlurredBackground(Lnet/minecraft/client/gui/GuiGraphics;)V", shift=At.Shift.BEFORE)}, cancellable=true, require=0)
    private void preRenderScreenBackground(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        MixinHelper.onRenderScreenBackground((class_437)class_437.class.cast(this), class_3322, callbackInfo);
    }

    @Inject(method={"renderTransparentBackground"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderTransparentBackground(class_332 class_3322, CallbackInfo callbackInfo) {
        MixinHelper.onRenderScreenBackground((class_437)class_437.class.cast(this), class_3322, callbackInfo);
    }

    @Inject(method={"clickCommandAction"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onClickCommand(class_746 class_7462, String string, class_437 class_4372, CallbackInfo callbackInfo) {
        if (MixinHelper.onClickCommand(string)) {
            callbackInfo.cancel();
        }
    }
}

