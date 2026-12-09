/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10889
 *  net.minecraft.class_1920
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_3610
 *  net.minecraft.class_4587
 *  net.minecraft.class_4588
 *  net.minecraft.class_776
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render;

import java.util.List;
import net.minecraft.class_10889;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_776;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_776.class})
public class MixinBlockRenderDispatcher {
    @Inject(method={"renderBatched"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderBatched(class_2680 class_26802, class_2338 class_23382, class_1920 class_19202, class_4587 class_45872, class_4588 class_45882, boolean bl, List<class_10889> list, CallbackInfo callbackInfo) {
        MixinHelper.onRenderBlock(class_26802, callbackInfo);
    }

    @Inject(method={"renderLiquid"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderLiquid(class_2338 class_23382, class_1920 class_19202, class_4588 class_45882, class_2680 class_26802, class_3610 class_36102, CallbackInfo callbackInfo) {
        MixinHelper.onRenderBlock(class_26802, callbackInfo);
    }
}

