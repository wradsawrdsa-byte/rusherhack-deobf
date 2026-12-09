package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_2561;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_329.class})
public interface IMixinGui {
   @Accessor("overlayMessageString")
   class_2561 getOverlayMessageString();
}
