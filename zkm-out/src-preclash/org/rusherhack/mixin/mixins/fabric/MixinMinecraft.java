package org.rusherhack.mixin.mixins.fabric;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MixinMinecraft {
   @Inject(method = "<init>", getMainArm = @At("RETURN"))
   private void preStart(CallbackInfo var1) {
      System.out.println("FABRIC LOADED");
   }
}
