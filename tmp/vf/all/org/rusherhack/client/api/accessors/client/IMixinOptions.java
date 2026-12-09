package org.rusherhack.client.api.accessors.client;

import net.minecraft.class_315;
import net.minecraft.class_7172;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_315.class})
public interface IMixinOptions {
   @Accessor("fov")
   @Mutable
   void setFov(class_7172<Integer> var1);
}
