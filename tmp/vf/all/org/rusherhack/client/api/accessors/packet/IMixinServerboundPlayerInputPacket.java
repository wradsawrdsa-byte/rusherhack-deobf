package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_10185;
import net.minecraft.class_2851;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2851.class})
public interface IMixinServerboundPlayerInputPacket {
   @Accessor("input")
   @Mutable
   void setInput(class_10185 var1);
}
