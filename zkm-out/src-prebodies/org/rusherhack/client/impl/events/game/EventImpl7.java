package org.rusherhack.client.impl.events.game;

import net.minecraft.class_639;
import net.minecraft.class_642;
import org.rusherhack.core.event.type.Event;

public final class EventImpl7 extends Event {
   private final class_639 member_0160;
   private final class_642 CommandImpl;
   private static boolean field_050B;

   public class_642 member_024E() {
      return this.CommandImpl;
   }

   public EventImpl7(class_639 var1, class_642 var2) {
      class_642 var6 = var2;
      EventImpl7 var7 = this;
      member_0219();
      super();
      var7.member_0160 = var1;
      var7.CommandImpl = var6;
   }

   public class_639 member_0225() {
      return this.member_0160;
   }

   public static void C_01F9(boolean var0) {
      field_050B = var0;
   }

   public static boolean member_0219() {
      return field_050B;
   }

   public static boolean EventCancellableImpl2() {
      boolean var0 = member_0219();
      return !var0;
   }

   static {
      if (EventCancellableImpl2()) {
         C_01F9(true);
      }
   }
}
