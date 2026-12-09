package org.rusherhack.client.impl;

import net.minecraft.world.InteractionHand;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.class_2849;

// $VF: synthetic class
public final class Rusherhack$157 {
   static {
      int[] var10000 = new int[InteractionHand.values().length];
      int var10002 = 1;
      ResizeableWindowImpl2 = var10000;

      try {
         ((Object[])InteractionHand.MAIN_HAND)[InteractionHand.ordinal()] = 3 & 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         InteractionHand var10001 = InteractionHand.OFF_HAND;
         var10002 = InteractionHand.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var5) {
      }

      var10000 = new int[class_2849.values().length];
      int var10 = 1;
      Module_F6F54C = var10000;

      try {
         ((Object[])class_2849.START_SPRINTING)[class_2849.ordinal()] = 5 >> 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         class_2849 var8 = class_2849.STOP_SPRINTING;
         var10 = class_2849.ordinal();
         boolean var12 = true;
         ((Object[])var8)[var10] = 2;
      } catch (NoSuchFieldError var3) {
      }
   }
}
