package org.rusherhack.client.api.accessors.gui;

import java.util.Map;
import java.util.UUID;
import net.minecraft.class_337;
import net.minecraft.class_345;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_337.class})
public interface IMixinBossHealthOverlay {
   @Accessor("events")
   Map<UUID, class_345> getEvents();
}
