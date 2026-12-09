package org.rusherhack.client.api.accessors.render;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.class_10093;
import net.minecraft.class_10093.class_331;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_10093.class})
public interface IMixinMapTextureManager {
   @Accessor("maps")
   Int2ObjectMap<class_331> getMaps();
}
