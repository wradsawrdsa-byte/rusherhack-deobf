package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_1735;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_465.class})
public interface IMixinAbstractContainerScreen {
   @Accessor("hoveredSlot")
   class_1735 getHoveredSlot();

   @Accessor("imageWidth")
   int getImageWidth();

   @Accessor("imageHeight")
   int getImageHeight();
}
