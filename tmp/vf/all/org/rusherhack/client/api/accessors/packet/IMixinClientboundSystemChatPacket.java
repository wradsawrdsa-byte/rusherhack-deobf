package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_2561;
import net.minecraft.class_7439;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_7439.class})
public interface IMixinClientboundSystemChatPacket {
   @Accessor("content")
   @Mutable
   void setContent(class_2561 var1);
}
