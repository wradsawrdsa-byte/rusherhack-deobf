package org.rusherhack.client;

import net.minecraft.world.Difficulty;

// $VF: synthetic class
public final class Rusherhack$117 {
   static {
      int[] var10000 = new int[Difficulty.values().length];
      int var10002 = 1;
      method_0291 = var10000;

      try {
         ((Object[])Difficulty.EASY)[Difficulty.ordinal()] = 3 & 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         Difficulty var10001 = Difficulty.NORMAL;
         var10002 = Difficulty.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         Difficulty var7 = Difficulty.PEACEFUL;
         var10002 = Difficulty.ordinal();
         boolean var12 = true;
         ((Object[])var7)[var10002] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         Difficulty var8 = Difficulty.HARD;
         var10002 = Difficulty.ordinal();
         boolean var13 = true;
         ((Object[])var8)[var10002] = 4;
      } catch (NoSuchFieldError var3) {
      }
   }
}
