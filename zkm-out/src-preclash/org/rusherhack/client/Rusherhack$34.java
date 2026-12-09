package org.rusherhack.client;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.system.IInteractions;

public final class Rusherhack$34 implements IInteractions {
   public static final Rusherhack$34 EventCancellableImpl5 = new Rusherhack$34();

   @Nullable
   @Override
   public BlockHitResult getBlockHitResult(BlockPos var1, boolean var2, boolean var3, double var4) {
      boolean var16 = var3;
      double var12 = var4;
      boolean var14 = var16;
      boolean var15 = var2;
      return GlobalsImpl7.ArgImpl11(var1, var15, var14, var12);
   }

   @Override
   public boolean useBlock(BlockPos var1, InteractionHand var2, boolean var3, boolean var4) {
      boolean var14 = var4;
      boolean var11 = var14;
      boolean var12 = var3;
      InteractionHand var13 = var2;
      return GlobalsImpl7.C_026D(var1, var13, var12, var11);
   }

   @Nullable
   @Override
   public BlockHitResult getBlockPlaceHitResult(BlockPos var1, boolean var2, boolean var3, double var4) {
      boolean var16 = var3;
      double var12 = var4;
      boolean var14 = var16;
      boolean var15 = var2;
      return GlobalsImpl7.Rusherhack$284(var1, var15, var14, var12);
   }

   private Rusherhack$34() {
   }

   @Override
   public boolean placeBlock(BlockPos var1, InteractionHand var2, boolean var3) {
      boolean var13 = var3;
      int var10002 = 3 & 5;
      int var10004 = 3 & 5;
      boolean var10 = var13;
      int var11 = var10002;
      InteractionHand var12 = var2;
      return GlobalsImpl7.member_0160(var1, var12, (var11 != 0), var10);
   }

   @Override
   public boolean useEntity(Entity var1, InteractionHand var2) {
      InteractionHand var10 = var2;
      InteractionHand var9 = var10;
      return GlobalsImpl7.Rusherhack$12(var1, var9);
   }

   @Override
   public boolean useBlock(BlockHitResult var1, InteractionHand var2, boolean var3) {
      boolean var12 = var3;
      boolean var10 = var12;
      InteractionHand var11 = var2;
      return GlobalsImpl7.Rusherhack$53(var1, var11, var10);
   }
}
