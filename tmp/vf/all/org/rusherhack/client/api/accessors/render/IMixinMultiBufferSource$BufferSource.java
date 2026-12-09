package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_9799;
import net.minecraft.class_4597.class_4598;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_4598.class})
public interface IMixinMultiBufferSource$BufferSource {
   @Accessor("sharedBuffer")
   class_9799 getSharedBuffer();

   @Accessor("sharedBuffer")
   @Mutable
   void setSharedBuffer(class_9799 var1);
}
