package org.rusherhack.client.impl;

import org.rusherhack.core.event.stage.Stage;

// $VF: synthetic class
public final class Rusherhack$53 {
   static {
      int[] var10000 = new int[Stage.values().length];
      int var10002 = 1;
      ElementBaseImpl = var10000;

      try {
         ((Object[])Stage.PRE)[Stage.ordinal()] = 3 & 5;
      } catch (NoSuchFieldError var4) {
      }

      try {
         Stage var10001 = Stage.POST;
         var10002 = Stage.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var3) {
      }
   }
}
