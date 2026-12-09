package org.rusherhack.client.api.system;

import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.utils.objects.PlayerRelation;

public interface IRelationManager {
   void addEnemy(String var1);

   default boolean isFriend(Entity var1) {
      Entity.getName();
      return isFriend(Component.getString());
   }

   boolean isFriend(String var1);

   void addFriend(String var1);

   void removeFriend(String var1);

   default boolean isEnemy(Entity var1) {
      Entity.getName();
      return isEnemy(Component.getString());
   }

   boolean isEnemy(String var1);

   default void addFriend(Entity var1) {
      Entity.getName();
      addFriend(Component.getString());
   }

   List<PlayerRelation> getEnemies();

   default void removeEnemy(Entity var1) {
      Entity.getName();
      removeEnemy(Component.getString());
   }

   default void removeFriend(Entity var1) {
      Entity.getName();
      removeFriend(Component.getString());
   }

   default void addEnemy(Entity var1) {
      Entity.getName();
      addEnemy(Component.getString());
   }

   void removeEnemy(String var1);

   List<PlayerRelation> getFriends();
}
