package org.rusherhack.client.api.accessors.packet;

import java.util.Map;
import java.util.UUID;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_7637;
import net.minecraft.class_7610.class_7612;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_634.class})
public interface IMixinClientPacketListener {
   @Accessor("lastSeenMessages")
   class_7637 getLastSeenMessages();

   @Accessor("signedMessageEncoder")
   class_7612 getSignedMessageEncoder();

   @Accessor("playerInfoMap")
   Map<UUID, class_640> getPlayerInfoMap();
}
