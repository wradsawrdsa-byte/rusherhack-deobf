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

@Mixin({class_1008.class})
public class MixinGlDebug {
   @Shadow
   @Final
   private static Logger field_4921;
   @Unique
   private static long lastMessage = 0L;

   @Inject(
      method = {"printDebugLog"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void printDebugLog(int var1, int var2, int var3, int var4, int var5, long var6, long var8, CallbackInfo var10) {
      if (System.currentTimeMillis() - lastMessage > 1000L) {
         lastMessage = System.currentTimeMillis();
         String var11 = GLDebugMessageCallback.getMessage(var5, var6);
         String var12 = String.format("OpenGL debug message (id=%d) (type=%s): %s", var3, class_1008.method_4228(var2), var11);
         field_4921.error(var12);
         StackTraceElement[] var13 = RenderSystem.renderThread.getStackTrace();

         for (StackTraceElement var17 : var13) {
            field_4921.error("\tat " + var17);
         }
      }

      var10.cancel();
   }

   @ModifyVariable(
      method = {"enableDebugCallback"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private static boolean enableSynchronous(boolean var0) {
      return System.getProperty("rusherhack.debug.opengl", "false").equalsIgnoreCase("true");
   }
}
