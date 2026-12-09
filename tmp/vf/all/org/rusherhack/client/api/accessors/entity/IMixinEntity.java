package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_4048;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1297.class})
public interface IMixinEntity {
   @Accessor("onGround")
   void setOnGround(boolean var1);

   @Accessor
   class_4048 getDimensions();

   @Accessor
   class_243 getStuckSpeedMultiplier();

   @Accessor("stuckSpeedMultiplier")
   void setStuckSpeedMultiplier(class_243 var1);

   @Accessor("wasTouchingWater")
   void setTouchingWater(boolean var1);

   @Invoker("collide")
   class_243 callCollide(class_243 var1);

   @Invoker("getSharedFlag")
   boolean invokeGetSharedFlag(int var1);

   @Invoker("setSharedFlag")
   void invokeSetSharedFlag(int var1, boolean var2);

   @Invoker("calculateViewVector")
   class_243 invokeCalculateViewVector(float var1, float var2);

   @Invoker("canAddPassenger")
   boolean invokeCanAddPassenger(class_1297 var1);
}
