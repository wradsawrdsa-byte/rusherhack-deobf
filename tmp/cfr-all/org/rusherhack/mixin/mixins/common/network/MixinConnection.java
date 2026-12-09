/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.class_2535
 *  net.minecraft.class_2596
 *  org.slf4j.Logger
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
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

@Mixin(value={class_2535.class}, priority=999)
public class MixinConnection {
    @Inject(method={"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void preChannelRead0(ChannelHandlerContext channelHandlerContext, class_2596<?> class_25962, CallbackInfo callbackInfo) {
        MixinHelper.onReceivePacket(class_25962, callbackInfo, false);
    }

    @Inject(method={"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"}, at={@At(value="TAIL")}, cancellable=true)
    private void postChannelRead0(ChannelHandlerContext channelHandlerContext, class_2596<?> class_25962, CallbackInfo callbackInfo) {
        MixinHelper.onReceivePacket(class_25962, callbackInfo, true);
    }

    @Inject(method={"sendPacket"}, at={@At(value="HEAD")}, cancellable=true)
    private void preSendPacket(class_2596<?> class_25962, ChannelFutureListener channelFutureListener, boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.sendPacket(class_25962, callbackInfo, false);
    }

    @Inject(method={"sendPacket"}, at={@At(value="RETURN")}, cancellable=true)
    private void postSendPacket(class_2596<?> class_25962, ChannelFutureListener channelFutureListener, boolean bl, CallbackInfo callbackInfo) {
        MixinHelper.sendPacket(class_25962, callbackInfo, true);
    }

    @Inject(method={"disconnect(Lnet/minecraft/network/DisconnectionDetails;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onDisconnect(CallbackInfo callbackInfo) {
        MixinHelper.onDisconnect(0, callbackInfo);
    }

    @Redirect(method={"exceptionCaught"}, at=@At(value="INVOKE", target="Lorg/slf4j/Logger;debug(Ljava/lang/String;Ljava/lang/Throwable;)V"), require=0)
    private void onLog(Logger logger, String string, Throwable throwable) {
        logger.warn(string, throwable);
    }
}

