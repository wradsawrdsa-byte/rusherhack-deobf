package org.rusherhack.client.api.events.world;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventEntity extends EventCancellable {
   private final class_1297 Rusherhack$130;
   private static int[] field_01D1;

   public EventEntity(class_1297 var1) {
      class_1297 var2 = var1;
      EventEntity var3 = this;
      super();
      var3.Rusherhack$130 = var2;
   }

   public class_1297 getEntity() {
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
