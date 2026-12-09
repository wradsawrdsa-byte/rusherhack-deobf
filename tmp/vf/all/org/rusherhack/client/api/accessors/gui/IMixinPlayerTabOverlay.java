package org.rusherhack.client.api.accessors.gui;

import java.util.Comparator;
import net.minecraft.class_355;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_355.class})
public interface IMixinPlayerTabOverlay {
   @Accessor("PLAYER_COMPARATOR")
   static Comparator<class_640> getPlayerComparator() {
      return null;
   }
}
