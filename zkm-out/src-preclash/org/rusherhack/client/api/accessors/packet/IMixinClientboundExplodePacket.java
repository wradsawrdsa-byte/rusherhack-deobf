package org.rusherhack.client.api.accessors.packet;

import java.util.Optional;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientboundExplodePacket.class)
public interface IMixinClientboundExplodePacket {
   @Accessor("playerKnockback")
   @Mutable
   void setPlayerKnockback(Optional<Vec3> var1);
}
