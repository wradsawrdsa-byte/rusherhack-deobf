package org.rusherhack.client.impl.events.game.render;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventCancellableImpl11 extends EventCancellable {
   private static String[] Ũ;

   public static void ί(String[] var0) {
      Ũ = var0;
   }

   public static String[] C_00DC() {
      return Ũ;
   }

   static {
      if (C_00DC() == null) {
         ί(new String[2]);
      }
   }
}
