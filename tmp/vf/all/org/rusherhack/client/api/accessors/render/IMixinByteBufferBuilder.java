package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_9799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_9799.class})
public interface IMixinByteBufferBuilder {
   @Accessor("pointer")
   long getPointer();
}
