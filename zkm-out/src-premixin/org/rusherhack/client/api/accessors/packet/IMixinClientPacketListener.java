package org.rusherhack.client.api.accessors.packet;

import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.LastSeenMessagesTracker;
import net.minecraft.network.chat.SignedMessageChain.class_7612;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPacketListener.class)
public interface IMixinClientPacketListener {
   @Accessor("lastSeenMessages")
   LastSeenMessagesTracker getLastSeenMessages();

   @Accessor("signedMessageEncoder")
   class_7612 getSignedMessageEncoder();

   @Accessor("playerInfoMap")
   Map<UUID, class_640> getPlayerInfoMap();
}
