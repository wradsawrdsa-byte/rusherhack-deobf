package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_2663;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2663.class})
public interface IMixinClientboundEntityEventPacket {
   @Accessor("entityId")
   int getEntityId();
}
