package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_765.class})
public interface IMixinLightTexture {
   @Accessor("updateLightTexture")
   void setUpdateLightTexture(boolean var1);
}
