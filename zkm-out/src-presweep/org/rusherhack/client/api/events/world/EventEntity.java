package org.rusherhack.client.api.events.world;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventEntity extends EventCancellable {
   private final class_1297 Rusherhack$130;
   private static int[] Ǒ;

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
      Ǒ = var0;
   }

   public static int[] Ж() {
      return Ǒ;
   }

   static {
      if (Ж() == null) {
         EventCancellableImpl16(new int[4]);
      }
   }
}
