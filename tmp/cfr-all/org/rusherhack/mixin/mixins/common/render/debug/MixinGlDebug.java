/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.class_1008
 *  org.lwjgl.opengl.GLDebugMessageCallback
 *  org.slf4j.Logger
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.render.debug;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_1008;
import org.lwjgl.opengl.GLDebugMessageCallback;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_1008.class})
public class MixinGlDebug {
    @Shadow
    @Final
    private static Logger field_4921;
    @Unique
    private static long lastMessage;

    @Inject(method={"printDebugLog"}, at={@At(value="HEAD")}, cancellable=true)
    private void printDebugLog(int n, int n2, int n3, int n4, int n5, long l, long l2, CallbackInfo callbackInfo) {
        if (System.currentTimeMillis() - lastMessage > 1000L) {
            StackTraceElement[] stackTraceElementArray;
            lastMessage = System.currentTimeMillis();
            String string = GLDebugMessageCallback.getMessage((int)n5, (long)l);
            String string2 = String.format("OpenGL debug message (id=%d) (type=%s): %s", n3, class_1008.method_4228((int)n2), string);
            field_4921.error(string2);
            for (StackTraceElement stackTraceElement : stackTraceElementArray = RenderSystem.renderThread.getStackTrace()) {
                field_4921.error("\tat " + String.valueOf(stackTraceElement));
            }
        }
        callbackInfo.cancel();
    }

    @ModifyVariable(method={"enableDebugCallback"}, at=@At(value="HEAD"), argsOnly=true)
    private static boolean enableSynchronous(boolean bl) {
        return System.getProperty("rusherhack.debug.opengl", "false").equalsIgnoreCase("true");
    }

    static {
        lastMessage = 0L;
    }
}

