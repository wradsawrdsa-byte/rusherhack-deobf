package org.rusherhack.client.impl.events.game.render;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventCancellableImpl11 extends EventCancellable {
   private static String[] C_0168;

   public static void C_03AF(String[] var0) {
      C_0168 = var0;
   }

   public static String[] C_00DC() {
      return C_0168;
   }

   static {
      if (C_00DC() == null) {
         C_03AF(new String[2]);
      }
   }
}
