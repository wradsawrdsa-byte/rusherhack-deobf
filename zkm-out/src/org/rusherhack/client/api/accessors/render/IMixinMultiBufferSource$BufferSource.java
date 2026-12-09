package org.rusherhack.client.api.accessors.render;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import net.minecraft.client.renderer.MultiBufferSource.class_4598;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_4598.class)
public interface IMixinMultiBufferSource$BufferSource {
   @Accessor("sharedBuffer")
   ByteBufferBuilder getSharedBuffer();

   @Accessor("sharedBuffer")
   @Mutable
   void setSharedBuffer(ByteBufferBuilder var1);
}
