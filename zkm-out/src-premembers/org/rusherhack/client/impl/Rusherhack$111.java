package org.rusherhack.client.impl;

import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;

// $VF: synthetic class
public final class Rusherhack$111 {
   static {
      int[] var10000 = new int[EventPlayerConnection$Action.values().length];
      int var10002 = 1;
      Rusherhack$9 = var10000;

      try {
         ((Object[])EventPlayerConnection$Action.LEAVE)[EventPlayerConnection$Action.ordinal()] = 3 >> 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         EventPlayerConnection$Action var10001 = EventPlayerConnection$Action.JOIN;
         var10002 = EventPlayerConnection$Action.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var3) {
      }
   }
}
