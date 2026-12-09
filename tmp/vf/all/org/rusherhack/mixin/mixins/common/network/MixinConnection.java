package org.rusherhack.mixin.mixins.common.network;

import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.rusherhack.mixin.MixinHelper;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_2535.class},
   priority = 999
)
public class MixinConnection {
   @Inject(
      method = {"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preChannelRead0(ChannelHandlerContext var1, class_2596<?> var2, CallbackInfo var3) {
      MixinHelper.onReceivePacket(var2, var3, false);
   }

   @Inject(
      method = {"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("TAIL")},
      cancellable = true
   )
   private void postChannelRead0(ChannelHandlerContext var1, class_2596<?> var2, CallbackInfo var3) {
      MixinHelper.onReceivePacket(var2, var3, true);
   }

   @Inject(
      method = {"sendPacket"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preSendPacket(class_2596<?> var1, ChannelFutureListener var2, boolean var3, CallbackInfo var4) {
      MixinHelper.sendPacket(var1, var4, false);
   }

   @Inject(
      method = {"sendPacket"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void postSendPacket(class_2596<?> var1, ChannelFutureListener var2, boolean var3, CallbackInfo var4) {
      MixinHelper.sendPacket(var1, var4, true);
   }

   @Inject(
      method = {"disconnect(Lnet/minecraft/network/DisconnectionDetails;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onDisconnect(CallbackInfo var1) {
      MixinHelper.onDisconnect(0, var1);
   }

   @Redirect(
      method = {"exceptionCaught"},
      at = @At(
         value = "INVOKE",
         target = "Lorg/slf4j/Logger;debug(Ljava/lang/String;Ljava/lang/Throwable;)V"
      ),
      require = 0
   )
   private void onLog(Logger var1, String var2, Throwable var3) {
      var1.warn(var2, var3);
   }
}
