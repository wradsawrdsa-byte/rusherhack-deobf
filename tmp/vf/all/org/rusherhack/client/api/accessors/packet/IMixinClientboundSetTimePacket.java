package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_2761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2761.class})
public interface IMixinClientboundSetTimePacket {
   @Mutable
   @Accessor("dayTime")
   void setDayTime(long var1);
}
