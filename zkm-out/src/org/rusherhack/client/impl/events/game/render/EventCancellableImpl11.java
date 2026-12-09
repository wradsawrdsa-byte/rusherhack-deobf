package org.rusherhack.client.impl.events.game.render;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventCancellableImpl11 extends EventCancellable {
   private static String[] member_0168;

   public static void member_03AF(String[] var0) {
      member_0168 = var0;
   }

   public static String[] C_00DC() {
      return member_0168;
   }

   static {
      if (C_00DC() == null) {
         member_03AF(new String[2]);
      }
   }
}
