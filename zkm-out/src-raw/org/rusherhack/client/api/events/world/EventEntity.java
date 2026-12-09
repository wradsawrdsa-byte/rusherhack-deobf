package org.rusherhack.client.api.events.world;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventEntity extends EventCancellable {
   private final class_1297 º;
   private static int[] Ǒ;

   public EventEntity(class_1297 var1) {
      class_1297 var2 = var1;
      EventEntity var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.º = var2;
   }

   public class_1297 getEntity() {
      return this.º;
   }

   public static void Ɔ(int[] var0) {
      Ǒ = var0;
   }

   public static int[] Ж() {
      return Ǒ;
   }

   static {
      if (Ж() == null) {
         Ɔ(new int[4]);
      }
   }
}
