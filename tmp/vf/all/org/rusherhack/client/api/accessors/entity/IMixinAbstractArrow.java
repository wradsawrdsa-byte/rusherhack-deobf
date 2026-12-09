package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1665;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1665.class})
public interface IMixinAbstractArrow {
   @Invoker("isInGround")
   boolean rh_invokeIsInGround();
}
