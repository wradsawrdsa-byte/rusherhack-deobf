package org.rusherhack.client.api.events.client.screen;

import net.minecraft.class_437;
import org.rusherhack.core.event.type.Event;

public abstract class EventScreen extends Event {
   private final class_437 Њ;
   private static String С;

   public class_437 getScreen() {
      return this.Њ;
   }

   public EventScreen(class_437 var1) {
      class_437 var2 = var1;
      EventScreen var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.Њ = var2;
   }

   public static void Ϫ(String var0) {
      С = var0;
   }

   public static String Ϲ() {
      return С;
   }

   static {
      if (Ϲ() != null) {
         Ϫ("Gme8mc");
      }
   }
}
