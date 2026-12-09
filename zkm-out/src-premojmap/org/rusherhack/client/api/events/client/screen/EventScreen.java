package org.rusherhack.client.api.events.client.screen;

import net.minecraft.class_437;
import org.rusherhack.core.event.type.Event;

public abstract class EventScreen extends Event {
   private final class_437 Rusherhack$76;
   private static String field_0421;

   public class_437 getScreen() {
      return this.Rusherhack$76;
   }

   public EventScreen(class_437 var1) {
      class_437 var2 = var1;
      EventScreen var3 = this;
      super();
      var3.Rusherhack$76 = var2;
   }

   public static void member_03EA(String var0) {
      field_0421 = var0;
   }

   public static String TextHudElementImpl12() {
      return field_0421;
   }

   static {
      if (TextHudElementImpl12() != null) {
         member_03EA("Gme8mc");
      }
   }
}
