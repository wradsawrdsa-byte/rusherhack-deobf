package org.rusherhack.client.api.events.world;

import net.minecraft.world.entity.Entity;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventEntity extends EventCancellable {
   private final Entity Rusherhack$130;
   private static int[] field_01D1;

   public EventEntity(Entity var1) {
      Entity var2 = var1;
      EventEntity var3 = this;
      super();
      var3.Rusherhack$130 = var2;
   }

   public Entity getEntity() {
      return this.Rusherhack$130;
   }

   public static void EventCancellableImpl16(int[] var0) {
      field_01D1 = var0;
   }

   public static int[] member_0416() {
      return field_01D1;
   }

   static {
      if (member_0416() == null) {
         EventCancellableImpl16(new int[4]);
      }
   }
}
