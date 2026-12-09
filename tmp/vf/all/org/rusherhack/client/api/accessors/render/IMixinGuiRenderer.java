package org.rusherhack.client.api.accessors.render;

import java.util.Map;
import net.minecraft.class_11228;
import net.minecraft.class_11239;
import net.minecraft.class_11256;
import net.minecraft.class_4597.class_4598;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_11228.class})
public interface IMixinGuiRenderer {
   @Accessor("bufferSource")
   class_4598 getBufferSource();

   @Accessor("pictureInPictureRenderers")
   Map<Class<? extends class_11256>, class_11239<?>> getPictureInPictureRenderers();

   @Accessor("pictureInPictureRenderers")
   @Mutable
   void setPictureInPictureRenderers(Map<Class<? extends class_11256>, class_11239<?>> var1);
}
