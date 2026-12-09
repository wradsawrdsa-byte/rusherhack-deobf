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

@Mixin({class_2535.class})
public interface IMixinConnection {
   @Accessor("channel")
   Channel getChannel();

   @Invoker("doSendPacket")
   void invokeDoSendPacket(class_2596<?> var1, @Nullable ChannelFutureListener var2, boolean var3);

   @Invoker("channelRead0")
   void invokeChannelRead0(ChannelHandlerContext var1, class_2596<?> var2);

   @Invoker("genericsFtw")
   static <T extends class_2547> void invokeGenericsFtw(class_2596<T> var0, class_2547 var1) {
   }
}
