package org.rusherhack.client.impl.events.game.render;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class ɶ extends EventCancellable {
   private static String[] Ũ;

   public static void ί(String[] var0) {
      Ũ = var0;
   }

   public static String[] Ü() {
      return Ũ;
   }

   static {
      if (Ü() == null) {
         ί(new String[2]);
      }
   }
}
