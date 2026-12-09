package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_12247;
import net.minecraft.class_1921;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1921.class})
public interface IMixinRenderType {
   @Accessor("state")
   class_12247 getRenderSetup();
}
