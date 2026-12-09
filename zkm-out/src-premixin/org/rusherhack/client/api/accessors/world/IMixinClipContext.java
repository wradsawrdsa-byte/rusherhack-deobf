package org.rusherhack.client.api.accessors.world;

import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.class_242;
import net.minecraft.world.level.ClipContext.class_3960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClipContext.class)
public interface IMixinClipContext {
   @Accessor("block")
   class_3960 getBlock();

   @Accessor("fluid")
   class_242 getFluid();

   @Accessor("collisionContext")
   CollisionContext getCollisionContext();
}
