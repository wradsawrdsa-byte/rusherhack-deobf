/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_315
 *  net.minecraft.class_332
 *  net.minecraft.class_355
 *  net.minecraft.class_640
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyConstant
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.client.gui.overlay;

import java.util.Comparator;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_315;
import net.minecraft.class_332;
import net.minecraft.class_355;
import net.minecraft.class_640;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_355.class})
public class MixinPlayerTabOverlay {
    @Shadow
    @Final
    private static Comparator<class_640> field_2156;

    @Inject(method={"getPlayerInfos"}, at={@At(value="RETURN")}, cancellable=true)
    private void getPlayerInfos(CallbackInfoReturnable<List<class_640>> callbackInfoReturnable) {
        MixinHelper.getTabListPlayers(callbackInfoReturnable, field_2156);
    }

    @Inject(method={"getNameForDisplay"}, at={@At(value="RETURN")}, cancellable=true)
    private void decorateName(class_640 class_6402, CallbackInfoReturnable<class_2561> callbackInfoReturnable) {
        MixinHelper.decorateName(class_6402, callbackInfoReturnable);
    }

    @Redirect(method={"render"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Options;getBackgroundColor(I)I"))
    private int getTablistItemColor(class_315 class_3152, int n) {
        return MixinHelper.getTabListItemColor(class_3152, n);
    }

    @ModifyConstant(method={"render"}, constant={@Constant(intValue=20)}, require=0)
    private int changeHeight(int n) {
        return MixinHelper.getTabListHeight(n);
    }

    @ModifyConstant(method={"render"}, constant={@Constant(intValue=-2147483648)})
    private int changeBackgroundColor(int n) {
        return MixinHelper.getTabListBackgroundColor(n);
    }

    @Inject(method={"renderPingIcon"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderPingIcon(class_332 class_3322, int n, int n2, int n3, class_640 class_6402, CallbackInfo callbackInfo) {
        MixinHelper.onRenderTablistPingIcon(class_3322, n + n2, n3, class_6402, callbackInfo);
    }
}

