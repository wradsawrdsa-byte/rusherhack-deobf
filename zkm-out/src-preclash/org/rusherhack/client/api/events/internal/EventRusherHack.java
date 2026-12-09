package org.rusherhack.client.api.events.internal;

import org.rusherhack.core.event.type.Event;

public class EventRusherHack extends Event {
   private static String[] member_0409;

   public static void member_0242(String[] var0) {
      member_0409 = var0;
   }

   public static String[] member_0464() {
      return member_0409;
   }

   static {
      if (member_0464() != null) {
         member_0242(new String[4]);
      }
   }
}
