package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ConnectScreen.class)
public class MixinConnectScreen {
   @Inject(method = "connect", getMainArm = @At("HEAD"))
   private void onConnect(Minecraft var1, ServerAddress var2, ServerData var3, TransferState var4, CallbackInfo var5) {
      MixinHelper.onConnectToServer(var2, var3);
   }
}
