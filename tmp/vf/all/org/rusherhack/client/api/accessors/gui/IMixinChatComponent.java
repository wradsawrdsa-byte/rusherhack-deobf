package org.rusherhack.client.api.accessors.gui;

import java.util.List;
import net.minecraft.class_303;
import net.minecraft.class_338;
import net.minecraft.class_303.class_7590;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_338.class})
public interface IMixinChatComponent {
   @Accessor("trimmedMessages")
   List<class_7590> getTrimmedMessages();

   @Accessor("allMessages")
   List<class_303> getAllMessages();

   @Accessor("chatScrollbarPos")
   int getChatScrollbarPos();

   @Invoker("refreshTrimmedMessages")
   void invokeRefreshTrimmedMessage();
}
