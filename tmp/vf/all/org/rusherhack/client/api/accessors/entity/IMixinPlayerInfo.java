package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1934;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_640.class})
public interface IMixinPlayerInfo {
   @Invoker("setGameMode")
   void invokeSetGameMode(class_1934 var1);
}
