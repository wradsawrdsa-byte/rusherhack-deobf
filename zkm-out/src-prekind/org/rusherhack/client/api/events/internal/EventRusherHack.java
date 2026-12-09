package org.rusherhack.client.api.events.internal;

import org.rusherhack.core.event.type.Event;

public class EventRusherHack extends Event {
   private static String[] C_0409;

   public static void C_0242(String[] var0) {
      C_0409 = var0;
   }

   public static String[] C_0464() {
      return C_0409;
   }

   static {
      if (C_0464() != null) {
         C_0242(new String[4]);
      }
   }
}
