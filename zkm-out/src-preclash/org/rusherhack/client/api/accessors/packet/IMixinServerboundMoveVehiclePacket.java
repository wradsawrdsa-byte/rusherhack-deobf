package org.rusherhack.client.api.accessors.packet;

import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ServerboundMoveVehiclePacket.class)
public interface IMixinServerboundMoveVehiclePacket {
   @Accessor("position")
   @Mutable
   void setPosition(Vec3 var1);

   @Accessor("yRot")
   @Mutable
   void setYaw(float var1);

   @Accessor("xRot")
   @Mutable
   void setPitch(float var1);
}
