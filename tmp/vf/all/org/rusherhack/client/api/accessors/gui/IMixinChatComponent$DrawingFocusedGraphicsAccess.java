package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   targets = {"net.minecraft.client.gui.components.ChatComponent$DrawingFocusedGraphicsAccess"}
)
public interface IMixinChatComponent$DrawingFocusedGraphicsAccess {
   @Accessor("graphics")
   class_332 rusherhack$getGraphics();
}
