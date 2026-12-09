package org.rusherhack.mixin;

import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.C_0183;
import org.rusherhack.core.event.stage.Stage;

// $VF: synthetic class
public final class Mixin {
   static {
      int[] var10000 = new int[C_0183.values().length];
      int var10002 = 1;
      k = var10000;

      try {
         ((Object[])C_0183.NORMAL)[C_0183.ordinal()] = 5 >> 2;
      } catch (NoSuchFieldError var9) {
      }

      try {
         C_0183 var10001 = C_0183.INFINITE;
         var10002 = C_0183.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var8) {
      }

      var10000 = new int[Dimension.values().length];
      int var16 = 1;
      EventImpl8 = var10000;

      try {
         ((Object[])Dimension.OVERWORLD)[Dimension.ordinal()] = 4 ^ 5;
      } catch (NoSuchFieldError var7) {
      }

      try {
         Dimension var12 = Dimension.NETHER;
         var16 = Dimension.ordinal();
         boolean var21 = true;
         ((Object[])var12)[var16] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         Dimension var13 = Dimension.END;
         var16 = Dimension.ordinal();
         boolean var22 = true;
         ((Object[])var13)[var16] = 3;
      } catch (NoSuchFieldError var5) {
      }

      var10000 = new int[Stage.values().length];
      int var19 = 1;
      C_0473 = var10000;

      try {
         ((Object[])Stage.PRE)[Stage.ordinal()] = 2 ^ 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         Stage var14 = Stage.POST;
         var19 = Stage.ordinal();
         boolean var23 = true;
         ((Object[])var14)[var19] = 2;
      } catch (NoSuchFieldError var3) {
      }
   }
}
