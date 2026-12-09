package org.rusherhack.client.api.accessors.gui;

import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Gui.class)
public interface IMixinGui {
   @Accessor("overlayMessageString")
   Component getOverlayMessageString();
}
