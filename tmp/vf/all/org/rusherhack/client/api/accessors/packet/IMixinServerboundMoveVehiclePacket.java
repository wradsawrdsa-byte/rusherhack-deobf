package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_243;
import net.minecraft.class_2833;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2833.class})
public interface IMixinServerboundMoveVehiclePacket {
   @Accessor("position")
   @Mutable
   void setPosition(class_243 var1);

   @Accessor("yRot")
   @Mutable
   void setYaw(float var1);

   @Accessor("xRot")
   @Mutable
   void setPitch(float var1);
}
