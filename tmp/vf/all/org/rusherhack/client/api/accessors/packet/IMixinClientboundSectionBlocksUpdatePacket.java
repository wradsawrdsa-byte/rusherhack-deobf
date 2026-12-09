package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_2637;
import net.minecraft.class_4076;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2637.class})
public interface IMixinClientboundSectionBlocksUpdatePacket {
   @Accessor("sectionPos")
   class_4076 getSectionPos();
}
