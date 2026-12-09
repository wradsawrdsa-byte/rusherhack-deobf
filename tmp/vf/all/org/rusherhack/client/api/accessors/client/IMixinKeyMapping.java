package org.rusherhack.client.api.accessors.client;

import net.minecraft.class_304;
import net.minecraft.class_3675.class_306;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_304.class})
public interface IMixinKeyMapping {
   @Accessor("key")
   class_306 getKey();

   @Invoker("release")
   void invokeReleaseKey();
}
