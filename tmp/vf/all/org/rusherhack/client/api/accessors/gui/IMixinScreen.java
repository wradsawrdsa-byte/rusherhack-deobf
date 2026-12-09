package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_364;
import net.minecraft.class_4068;
import net.minecraft.class_437;
import net.minecraft.class_6379;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_437.class})
public interface IMixinScreen {
   @Accessor("initialized")
   boolean isInitialized();

   @Invoker("addRenderableWidget")
   <T extends class_364 & class_4068 & class_6379> T invokeAddRenderableWidget(T var1);

   @Invoker("removeWidget")
   void invokeRemoveWidget(class_364 var1);
}
