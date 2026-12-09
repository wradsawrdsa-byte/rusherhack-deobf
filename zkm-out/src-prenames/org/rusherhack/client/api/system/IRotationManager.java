package org.rusherhack.client.api.system;

import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3965;

public interface IRotationManager {
   default void updateRotation(class_2338 var1, float var2) {
      float var11 = var2;
      float var9 = var11;
      Object var10 = null;
      updateRotation(var1, (class_2350)var10, var9);
   }

   boolean isLookingAt(class_1297 var1);

   void updateRotation(float var1, float var2, float var3);

   void updateRotation(class_2338 var1, class_2350 var2, float var3);

   void updateRotation(class_1297 var1, float var2);

   class_3965 getLookRaycast(class_2338 var1);

   boolean isLookingAt(class_2338 var1, class_2350 var2);

   default void updateRotation(class_2338 var1) {
      class_2338 var9 = var1;
      float var8 = 180.0F;
      updateRotation(var9, var8);
   }

   default void updateRotation(class_1297 var1) {
      class_1297 var9 = var1;
      float var8 = 180.0F;
      updateRotation(var9, var8);
   }

   default void updateRotation(float var1, float var2) {
      float var3 = var2;
      updateRotation(var1, var3, 180.0F);
   }

   default boolean isLookingAt(class_3965 var1, boolean var2) {
      class_3965 var10 = var1;
      class_3965.method_17777();
      class_3965 var10003 = var2 ? var10 : null;
      Object var10004 = null;
      Object var9 = var10004;
      return isLookingAt((class_2338)var10003, (class_2350)var9);
   }

   default boolean isLookingAt(class_2338 var1) {
      class_2338 var9 = var1;
      Object var8 = null;
      return isLookingAt(var9, (class_2350)var8);
   }

   default boolean isLookingAt(class_3965 var1) {
      class_3965 var9 = var1;
      int var8 = 2 ^ 3;
      return isLookingAt(var9, (var8 != 0));
   }

   void updateRotation(class_3965 var1, float var2);

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
