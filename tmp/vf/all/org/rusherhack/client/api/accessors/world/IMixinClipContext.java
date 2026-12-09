package org.rusherhack.client.api.accessors.world;

import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_3959.class})
public interface IMixinClipContext {
   @Accessor("block")
   class_3960 getBlock();

   @Accessor("fluid")
   class_242 getFluid();

   @Accessor("collisionContext")
   class_3726 getCollisionContext();
}
