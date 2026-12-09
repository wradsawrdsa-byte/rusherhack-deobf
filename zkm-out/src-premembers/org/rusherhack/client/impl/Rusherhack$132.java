package org.rusherhack.client.impl;

import org.rusherhack.client.api.events.client.EventQuit$Reason;

// $VF: synthetic class
public final class Rusherhack$132 {
   static {
      int[] var10000 = new int[EventQuit$Reason.values().length];
      int var10002 = 1;
      v = var10000;

      try {
         ((Object[])EventQuit$Reason.DISCONNECT)[EventQuit$Reason.ordinal()] = 3 & 5;
      } catch (NoSuchFieldError var4) {
      }

      try {
         EventQuit$Reason var10001 = EventQuit$Reason.GAME_QUIT;
         var10002 = EventQuit$Reason.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var3) {
      }
   }
}
