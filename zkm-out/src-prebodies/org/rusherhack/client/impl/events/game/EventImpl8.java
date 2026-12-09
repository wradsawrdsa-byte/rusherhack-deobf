package org.rusherhack.client.impl.events.game;

import net.minecraft.class_304;
import org.rusherhack.core.event.type.Event;

public abstract class EventImpl8 extends Event {
   private final class_304 member_0580;
   private static boolean Rusherhack$53;

   public class_304 GlobalsImpl14() {
      return this.member_0580;
   }

   public EventImpl8(class_304 var1) {
      class_304 var2 = var1;
      EventImpl8 var3 = this;
      member_02A4();
      super();
      var3.member_0580 = var2;
   }

   public static void EventImpl10(boolean var0) {
      Rusherhack$53 = var0;
   }

   public static boolean method_0434() {
      return Rusherhack$53;
   }

   public static boolean member_02A4() {
      boolean var0 = method_0434();
      return !var0;
   }

   static {
      if (!member_02A4()) {
         EventImpl10(true);
      }
   }
}
