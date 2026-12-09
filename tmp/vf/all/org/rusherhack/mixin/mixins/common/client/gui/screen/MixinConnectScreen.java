package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_412.class})
public class MixinConnectScreen {
   @Inject(
      method = {"connect"},
      at = {@At("HEAD")}
   )
   private void onConnect(class_310 var1, class_639 var2, class_642 var3, class_9112 var4, CallbackInfo var5) {
      MixinHelper.onConnectToServer(var2, var3);
   }
}
