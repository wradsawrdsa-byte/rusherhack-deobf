package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_10865;
import net.minecraft.class_12289;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_10865.class})
public interface IMixinGlDevice {
   @Accessor("defaultShaderSource")
   class_12289 getDefaultShaderSource();
}
