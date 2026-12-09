package org.rusherhack.client.api.events.network;

import net.minecraft.class_2596;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventPacket extends EventCancellable {
   private final class_2596<?> i;
   private static String C_012F;

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public class_2596<?> getPacket() {
      return this.i;
   }

   public EventPacket(class_2596<?> var1) {
      class_2596 var5 = var1;
      EventPacket var6 = this;
      C_00EE();
      super();
      var6.i = var5;
   }

   public static void C_042C(String var0) {
      C_012F = var0;
   }

   public static String C_00EE() {
      return C_012F;
   }

   static {
      if (C_00EE() == null) {
         C_042C("PS9cRb");
      }
   }
}
