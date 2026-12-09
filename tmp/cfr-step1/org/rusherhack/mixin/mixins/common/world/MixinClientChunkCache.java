/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.class_1923
 *  net.minecraft.class_2540
 *  net.minecraft.class_2818
 *  net.minecraft.class_2902$class_2903
 *  net.minecraft.class_631
 *  net.minecraft.class_638
 *  net.minecraft.class_6603$class_6605
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.world;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.class_1923;
import net.minecraft.class_2540;
import net.minecraft.class_2818;
import net.minecraft.class_2902;
import net.minecraft.class_631;
import net.minecraft.class_638;
import net.minecraft.class_6603;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_631.class})
public class MixinClientChunkCache {
    @Shadow
    @Final
    public class_638 field_16525;

    @Inject(method={"replaceWithPacketData"}, at={@At(value="HEAD")})
    private void preLoadChunk(int n, int n2, class_2540 class_25402, Map<class_2902.class_2903, long[]> map, Consumer<class_6603.class_6605> consumer, CallbackInfoReturnable<class_2818> callbackInfoReturnable) {
        MixinHelper.onLoadChunk(n, n2, this.field_16525.method_8497(n, n2), callbackInfoReturnable, -1);
    }

    @Inject(method={"replaceWithPacketData"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientLevel;onChunkLoaded(Lnet/minecraft/world/level/ChunkPos;)V", shift=At.Shift.BEFORE)})
    private void onLoadChunk(int n, int n2, class_2540 class_25402, Map<class_2902.class_2903, long[]> map, Consumer<class_6603.class_6605> consumer, CallbackInfoReturnable<class_2818> callbackInfoReturnable, @Local class_2818 class_28182) {
        MixinHelper.onLoadChunk(n, n2, class_28182, callbackInfoReturnable, 0);
    }

    @Inject(method={"replaceWithPacketData"}, at={@At(value="RETURN")})
    private void postLoadChunk(int n, int n2, class_2540 class_25402, Map<class_2902.class_2903, long[]> map, Consumer<class_6603.class_6605> consumer, CallbackInfoReturnable<class_2818> callbackInfoReturnable) {
        MixinHelper.onLoadChunk(n, n2, this.field_16525.method_8497(n, n2), callbackInfoReturnable, 1);
    }

    @Inject(method={"drop"}, at={@At(value="RETURN")})
    private void postUnloadChunk(class_1923 class_19232, CallbackInfo callbackInfo) {
        MixinHelper.onUnloadChunk(class_19232.field_9181, class_19232.field_9180, callbackInfo);
    }
}

