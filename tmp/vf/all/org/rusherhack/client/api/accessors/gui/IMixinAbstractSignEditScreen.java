package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_7743;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_7743.class})
public interface IMixinAbstractSignEditScreen {
   @Accessor("messages")
   String[] getMessages();
}
