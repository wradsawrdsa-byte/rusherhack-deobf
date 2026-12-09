package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_4184.class})
public interface IMixinCamera {
   @Invoker("setPosition")
   void invokeSetPosition(double var1, double var3, double var5);

   @Invoker("setRotation")
   void invokeSetRotation(float var1, float var2);
}
