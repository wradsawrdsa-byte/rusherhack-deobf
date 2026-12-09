package org.rusherhack.client.api.system;

import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import org.rusherhack.client.api.utils.objects.PlayerRelation;

public interface IRelationManager {
   void addEnemy(String var1);

   default boolean isFriend(class_1297 var1) {
      class_1297.method_5477();
      return isFriend(class_2561.getString());
   }

   boolean isFriend(String var1);

   void addFriend(String var1);

   void removeFriend(String var1);

   default boolean isEnemy(class_1297 var1) {
      class_1297.method_5477();
      return isEnemy(class_2561.getString());
   }

   boolean isEnemy(String var1);

   default void addFriend(class_1297 var1) {
      class_1297.method_5477();
      addFriend(class_2561.getString());
   }

   List<PlayerRelation> getEnemies();

   default void removeEnemy(class_1297 var1) {
      class_1297.method_5477();
      removeEnemy(class_2561.getString());
   }

   default void removeFriend(class_1297 var1) {
      class_1297.method_5477();
      removeFriend(class_2561.getString());
   }

   default void addEnemy(class_1297 var1) {
      class_1297.method_5477();
      addEnemy(class_2561.getString());
   }

   void removeEnemy(String var1);

   List<PlayerRelation> getFriends();
}
