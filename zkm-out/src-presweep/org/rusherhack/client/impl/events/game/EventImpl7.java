package org.rusherhack.client.impl.events.game;

import net.minecraft.class_639;
import net.minecraft.class_642;
import org.rusherhack.core.event.type.Event;

public final class EventImpl7 extends Event {
   private final class_639 Š;
   private final class_642 CommandImpl;
   private static boolean ԋ;

   public class_642 Ɏ() {
      return this.CommandImpl;
   }

   public EventImpl7(class_639 var1, class_642 var2) {
      class_642 var6 = var2;
      EventImpl7 var7 = this;
      ș();
      super();
      var7.Š = var1;
      var7.CommandImpl = var6;
   }

   public class_639 ȥ() {
      return this.Š;
   }

   public static void C_01F9(boolean var0) {
      ԋ = var0;
   }

   public static boolean ș() {
      return ԋ;
   }

   public static boolean EventCancellableImpl2() {
      boolean var0 = ș();
      return !var0;
   }

   static {
      if (EventCancellableImpl2()) {
         C_01F9(true);
      }
   }
}
