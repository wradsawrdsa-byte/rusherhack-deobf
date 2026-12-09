package org.rusherhack.client;

import net.minecraft.world.phys.HitResult.class_240;

// $VF: synthetic class
public final class Rusherhack$105 {
   static {
      int[] var10000 = new int[class_240.values().length];
      int var10002 = 1;
      field_0113 = var10000;

      try {
         ((Object[])class_240.ENTITY)[class_240.ordinal()] = 3 & 5;
      } catch (NoSuchFieldError var4) {
      }

      try {
         class_240 var10001 = class_240.BLOCK;
         var10002 = class_240.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var3) {
      }
   }
}
