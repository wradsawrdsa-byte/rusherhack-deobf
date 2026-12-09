package org.rusherhack.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;

public final class GlobalsImpl6 implements Globals {
   @Deprecated
   public static boolean C_0492(BlockPos var0) {
      int var3 = GlobalsImpl11.field_054E();
      BlockPos var4 = var0;
      Block.defaultBlockState();
      BlockPos var9 = var4;
      VoxelShape var11 = BlockState.g(Globals.mc.level, var9);
      ClientLevel var10003 = VoxelShape.isEmpty();
      if (var3 == 0) {
         if (var10003 != false) {
            int var10005 = 3 & 5;
            return true & true;
         }

         var10003 = Globals.mc.level;
         Object var10004 = null;
         double var10007 = BlockPos.getX();
         VoxelShape var10 = VoxelShape.move(BlockPos.getY(), (double)var4, BlockPos.getZ());
         ClientLevel.method_8611((Entity)var4, var10);
      }

      return (boolean)var10003;
   }

   @Deprecated
   public static boolean C_027A(BlockPos var0) {
      int var3 = GlobalsImpl11.field_054E();
      BlockPos var4 = var0;
      int var10000 = C_0109(var4);
      if (var3 == 0) {
         if (var10000 == 0) {
            Direction[] var7;
            int var5 = (var7 = Direction.values()).length;
            BlockPos var10 = 3 & 4;
            boolean var12 = true;
            BlockPos var6 = var10;

            while (true) {
               BlockPos var10003;
               if (var10 < var5) {
                  Direction var8 = var7[var6];
                  var10 = var4;
                  var0 = BlockPos.a(Direction.getUnitVec3i());
                  var10003 = ClientLevel.isEmptyBlock(var0);
                  if (var3 == 0) {
                     if (var3 != 0) {
                        continue;
                     }

                     if (var10003 == false) {
                        var10003 = C_0492(var0);
                        if (var3 != 0) {
                           continue;
                        }

                        if (var10003 != false) {
                           ClientLevel.getBlockState(var4);
                           boolean var10005 = BlockState.canBeReplaced();
                           if (var3 != 0) {
                              return var10005;
                           }

                           if (var10005 || var3 != 0) {
                              boolean var10007 = true;
                              return true;
                           }
                        }
                     }

                     var10003 = ++var6;
                     continue;
                  }
               } else {
                  boolean var11 = false;
                  var12 = true;
               }

               return (boolean)var10003;
            }
         }

         var10000 = 3 & 4;
         boolean var10002 = true;
      }

      return (var10000 != 0);
   }

   @Deprecated
   public static Player HudManagerImpl(Entity var0) {
      float var7 = -1.0F;
      return method_01DE(var0, var7);
   }

   @Deprecated
   public static boolean C_0109(BlockPos var0) {
      int var3 = GlobalsImpl11.field_054E();
      ClientLevel.getBlockState(var0);
      if (!BlockState.canBeReplaced()) {
         int var4 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   @Deprecated
   public static Player method_01DE(Entity var0, float var1) {
      float var3 = var1;
      Entity var4 = var0;
      Entity.dP();
      double var10004 = Entity.dR();
      double var10006 = Entity.dV();
      double var10007 = var3;
      Entity var2 = var4;
      return ClientLevel.a(var10004, (double)var4, var10006, var10007, var1x -> lambda$getClosestPlayerToEntity$0(var2, var1x));
   }

   @Deprecated
   public static List<BlockPos> A(BlockPos var0, float var1) {
      BlockPos var8 = var0;
      ArrayList var9 = new ArrayList();
      GlobalsImpl11.field_054E();
      int var6 = BlockPos.getX();
      int var7 = BlockPos.getZ();
      BlockPos var4 = var8;
      int var11;
      int var10002 = var11 = var6 - (int)var1;

      label37:
      while (var10002 <= var6 + var1) {
         int var5;
         var10002 = var5 = var7 - (int)var1;

         while (var10002 <= var7 + var1) {
            double var12;
            var10002 = (var12 = (double)((var6 - var11) * (var6 - var11) + (var7 - var5) * (var7 - var5)) - var1 * var1) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (var4 != false) {
               continue label37;
            }

            if (var4 == false) {
               if (var10002 < 0) {
                  BlockPos var10003 = new BlockPos();
                  this((int)var8, BlockPos.getY(), var5);
                  BlockPos var10 = var10003;
                  List.add(var10);
               }

               var10002 = ++var5;
            }
         }

         var10002 = ++var11;
      }

      return var9;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
