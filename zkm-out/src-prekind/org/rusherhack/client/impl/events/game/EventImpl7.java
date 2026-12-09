package org.rusherhack.client.impl.events.game;

import net.minecraft.class_639;
import net.minecraft.class_642;
import org.rusherhack.core.event.type.Event;

public final class EventImpl7 extends Event {
   private final class_639 C_0160;
   private final class_642 CommandImpl;
   private static boolean C_050B;

   public class_642 C_024E() {
      return this.CommandImpl;
   }

   public EventImpl7(class_639 var1, class_642 var2) {
      class_642 var6 = var2;
      EventImpl7 var7 = this;
      C_0219();
      super();
      var7.C_0160 = var1;
      var7.CommandImpl = var6;
   }

   public class_639 C_0225() {
      return this.C_0160;
   }

   public static void C_01F9(boolean var0) {
      C_050B = var0;
   }

   public static boolean C_0219() {
      return C_050B;
   }

   public static boolean EventCancellableImpl2() {
      boolean var0 = C_0219();
      return !var0;
   }

   static {
      if (EventCancellableImpl2()) {
         C_01F9(true);
      }
   }
}
