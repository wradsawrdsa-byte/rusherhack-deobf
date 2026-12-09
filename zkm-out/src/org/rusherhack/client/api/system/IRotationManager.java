package org.rusherhack.client.api.system;

import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.BlockHitResult;

public interface IRotationManager {
   default void updateRotation(BlockPos var1, float var2) {
      float var11 = var2;
      float var9 = var11;
      Object var10 = null;
      updateRotation(var1, (Direction)var10, var9);
   }

   boolean isLookingAt(Entity var1);

   void updateRotation(float var1, float var2, float var3);

   void updateRotation(BlockPos var1, Direction var2, float var3);

   void updateRotation(Entity var1, float var2);

   BlockHitResult getLookRaycast(BlockPos var1);

   boolean isLookingAt(BlockPos var1, Direction var2);

   default void updateRotation(BlockPos var1) {
      BlockPos var9 = var1;
      float var8 = 180.0F;
      updateRotation(var9, var8);
   }

   default void updateRotation(Entity var1) {
      Entity var9 = var1;
      float var8 = 180.0F;
      updateRotation(var9, var8);
   }

   default void updateRotation(float var1, float var2) {
      float var3 = var2;
      updateRotation(var1, var3, 180.0F);
   }

   default boolean isLookingAt(BlockHitResult var1, boolean var2) {
      BlockHitResult var10 = var1;
      BlockHitResult.getBlockPos();
      BlockHitResult var10003 = var2 ? var10 : null;
      Object var10004 = null;
      Object var9 = var10004;
      return isLookingAt((BlockPos)var10003, (Direction)var9);
   }

   default boolean isLookingAt(BlockPos var1) {
      BlockPos var9 = var1;
      Object var8 = null;
      return isLookingAt(var9, (Direction)var8);
   }

   default boolean isLookingAt(BlockHitResult var1) {
      BlockHitResult var9 = var1;
      int var8 = 2 ^ 3;
      return isLookingAt(var9, (var8 != 0));
   }

   void updateRotation(BlockHitResult var1, float var2);

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
