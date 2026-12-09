package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_433;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_433.class})
public interface IMixinPauseScreen {
   @Invoker("lambda$createPauseMenu$6")
   void disconnect();
}
