/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.class_2535
 *  net.minecraft.class_2547
 *  net.minecraft.class_2596
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.client;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_2535.class})
public interface IMixinConnection {
    @Accessor(value="channel")
    public Channel getChannel();

    @Invoker(value="doSendPacket")
    public void invokeDoSendPacket(class_2596<?> var1, @Nullable ChannelFutureListener var2, boolean var3);

    @Invoker(value="channelRead0")
    public void invokeChannelRead0(ChannelHandlerContext var1, class_2596<?> var2);

    @Invoker(value="genericsFtw")
    public static <T extends class_2547> void invokeGenericsFtw(class_2596<T> class_25962, class_2547 class_25472) {
    }
}

