package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_9812;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_419.class})
public interface IMixinDisconnectedScreen {
   @Accessor("parent")
   class_437 getParent();

   @Accessor("details")
   class_9812 getDetails();
}
