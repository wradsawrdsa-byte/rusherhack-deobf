package org.rusherhack.client.api.events.network;

import net.minecraft.class_2596;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventPacket extends EventCancellable {
   private final class_2596<?> i;
   private static String member_012F;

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
      member_00EE();
      super();
      var6.i = var5;
   }

   public static void member_042C(String var0) {
      member_012F = var0;
   }

   public static String member_00EE() {
      return member_012F;
   }

   static {
      if (member_00EE() == null) {
         member_042C("PS9cRb");
      }
   }
}
