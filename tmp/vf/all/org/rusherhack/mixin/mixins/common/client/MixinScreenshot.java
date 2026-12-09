package org.rusherhack.mixin.mixins.common.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTexture;
import java.util.function.Consumer;
import net.minecraft.class_1011;
import net.minecraft.class_318;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_318.class},
   priority = 1001
)
public class MixinScreenshot {
   @Inject(
      method = {"lambda$takeScreenshot$4"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/function/Consumer;accept(Ljava/lang/Object;)V",
         shift = Shift.BEFORE
      )},
      cancellable = true,
      require = 0
   )
   private static void preScreenshot(
      CommandEncoder var0, GpuBuffer var1, int var2, int var3, int var4, GpuTexture var5, Consumer var6, CallbackInfo var7, @Local class_1011 var8
   ) {
      MixinHelper.onScreenshot(var8, var7);
   }
}
