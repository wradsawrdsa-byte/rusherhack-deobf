package org.rusherhack.client.api.events.client.screen;

import net.minecraft.class_437;
import org.rusherhack.core.event.type.Event;

public abstract class EventScreen extends Event {
   private final class_437 Rusherhack$76;
   private static String С;

   public class_437 getScreen() {
      return this.Rusherhack$76;
   }

   public EventScreen(class_437 var1) {
      class_437 var2 = var1;
      EventScreen var3 = this;
      super();
      var3.Rusherhack$76 = var2;
   }

   public static void Ϫ(String var0) {
      С = var0;
   }

   public static String TextHudElementImpl12() {
      return С;
   }

   static {
      if (TextHudElementImpl12() != null) {
         Ϫ("Gme8mc");
      }
   }
}
