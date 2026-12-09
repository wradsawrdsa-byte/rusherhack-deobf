package org.rusherhack.mixin.util;

import net.minecraft.client.gui.Font.DisplayMode;

// $VF: synthetic class
public final class Mixin$2 {
   static {
      int[] var10000 = new int[class_6415.values().length];
      int var10002 = 1;
      X = var10000;

      try {
         ((Object[])class_6415.NORMAL)[class_6415.ordinal()] = 2 ^ 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         class_6415 var10001 = class_6415.SEE_THROUGH;
         var10002 = class_6415.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         class_6415 var6 = class_6415.POLYGON_OFFSET;
         var10002 = class_6415.ordinal();
         boolean var9 = true;
         ((Object[])var6)[var10002] = 3;
      } catch (NoSuchFieldError var3) {
      }
   }
}
