package org.rusherhack.client.api.system;

import java.util.Collection;
import net.minecraft.world.entity.player.Input;
import net.minecraft.client.multiplayer.PlayerInfo;

public interface IServerState {
   float getPing();

   int getPlayerSlot();

   default float getTPS() {
      int var10003 = 3 >> 1;
      return getTPS((3 >> 1 != 0));
   }

   float getPlayerPitch();

   float getPlayerYaw();

   Collection<class_640> getOnlinePlayers();

   long getLastUpdate();

   float getTPS(boolean var1);

   double getPlayerY();

   class_10185 getInput();

   boolean isPlayerSprinting();

   double getPlayerX();

   double getPlayerZ();

   String getServerIP();

   boolean isPlayerSneaking();
}
