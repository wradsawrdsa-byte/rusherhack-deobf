package org.rusherhack.client.api.events.internal;

import org.rusherhack.core.event.type.Event;

public class EventRusherHack extends Event {
   private static String[] Љ;

   public static void ɂ(String[] var0) {
      Љ = var0;
   }

   public static String[] Ѥ() {
      return Љ;
   }

   static {
      if (Ѥ() != null) {
         ɂ(new String[4]);
      }
   }
}
