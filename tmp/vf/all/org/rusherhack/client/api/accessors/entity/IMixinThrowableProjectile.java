package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1682;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1682.class})
public interface IMixinThrowableProjectile {
   @Invoker("getDefaultGravity")
   double invokeGetGravity();
}
