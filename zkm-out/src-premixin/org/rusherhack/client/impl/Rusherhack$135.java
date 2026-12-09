package org.rusherhack.client.impl;

import net.minecraft.world.InteractionHand;

// $VF: synthetic class
public final class Rusherhack$135 {
   static {
      int[] var10000 = new int[InteractionHand.values().length];
      int var10002 = 1;
      member_00FF = var10000;

      try {
         ((Object[])InteractionHand.MAIN_HAND)[InteractionHand.ordinal()] = 3 >> 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         InteractionHand var10001 = InteractionHand.OFF_HAND;
         var10002 = InteractionHand.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var3) {
      }
   }
}
