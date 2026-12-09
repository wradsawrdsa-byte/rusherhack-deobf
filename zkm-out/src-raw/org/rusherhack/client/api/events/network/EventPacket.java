package org.rusherhack.client.api.events.network;

import net.minecraft.class_2596;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventPacket extends EventCancellable {
   private final class_2596<?> i;
   private static String į;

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
      î();
      var6./* $VF: Unable to resugar constructor */<init>();
      var6.i = var5;
   }

   public static void Ь(String var0) {
      į = var0;
   }

   public static String î() {
      return į;
   }

   static {
      if (î() == null) {
         Ь("PS9cRb");
      }
   }
}
