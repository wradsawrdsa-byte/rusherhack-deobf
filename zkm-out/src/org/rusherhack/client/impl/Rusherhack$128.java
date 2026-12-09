package org.rusherhack.client.impl;

import net.minecraft.world.item.ItemUseAnimation;

// $VF: synthetic class
public final class Rusherhack$128 {
   static {
      int[] var10000 = new int[ItemUseAnimation.values().length];
      int var10002 = 1;
      C_057F = var10000;

      try {
         ((Object[])ItemUseAnimation.EAT)[ItemUseAnimation.ordinal()] = 3 & 5;
      } catch (NoSuchFieldError var4) {
      }

      try {
         ItemUseAnimation var10001 = ItemUseAnimation.DRINK;
         var10002 = ItemUseAnimation.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var3) {
      }
   }
}
