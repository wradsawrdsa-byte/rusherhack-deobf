package org.rusherhack.client.impl;

import net.minecraft.core.Direction;

// $VF: synthetic class
public final class Rusherhack$61 {
   static {
      int[] var10000 = new int[Direction.values().length];
      int var10002 = 1;
      field_0240 = var10000;

      try {
         ((Object[])Direction.SOUTH)[Direction.ordinal()] = 5 >> 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         Direction var10001 = Direction.WEST;
         var10002 = Direction.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         Direction var6 = Direction.EAST;
         var10002 = Direction.ordinal();
         boolean var9 = true;
         ((Object[])var6)[var10002] = 3;
      } catch (NoSuchFieldError var3) {
      }
   }
}
