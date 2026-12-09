package org.rusherhack.client.api.accessors.gui;

import java.util.List;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.GuiMessage.class_7590;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChatComponent.class)
public interface IMixinChatComponent {
   @Accessor("trimmedMessages")
   List<class_7590> getTrimmedMessages();

   @Accessor("allMessages")
   List<GuiMessage> getAllMessages();

   @Accessor("chatScrollbarPos")
   int getChatScrollbarPos();

   @Invoker("refreshTrimmedMessages")
   void invokeRefreshTrimmedMessage();
}
