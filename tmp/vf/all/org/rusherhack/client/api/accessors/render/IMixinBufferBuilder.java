package org.rusherhack.client.api.accessors.render;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.class_287;
import net.minecraft.class_9799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_287.class})
public interface IMixinBufferBuilder {
   @Accessor("building")
   boolean isBuilding();

   @Accessor("buffer")
   class_9799 getBuffer();

   @Accessor("vertexPointer")
   long getVertexPointer();

   @Invoker("beginVertex")
   long invokeBeginVertex();

   @Accessor("format")
   VertexFormat getFormat();
}
