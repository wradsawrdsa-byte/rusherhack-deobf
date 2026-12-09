package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_2824;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2824.class})
public interface IMixinServerboundInteractPacket {
   @Accessor("entityId")
   int getEntityId();
}
