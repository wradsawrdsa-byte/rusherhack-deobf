package org.rusherhack.client;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;

public final class GlobalsImpl2 implements Globals {
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Vec3 member_01B1(Vec3 var0, Vec3 var1, LivingEntity var2, int var3) {
      int var6 = B.member_0168();
      Vec3 var10000 = var0;
      var0 = var1;
      if (var6 != 0) {
         var1 = var0;
         int var10001 = 5 >> 2;
         int var10003 = 5 >> 2;
         label236:
         if (var3 >= var10001) {
            double var46 = Vec3.lengthSqr();
            double var10002 = 1.0E-5;
            if (var6 != 0) {
               if (var46 < 1.0E-5) {
                  break label236;
               }

               var46 = var0.x * var0.x + var0.z * var0.z;
               var10002 = var0.x * var0.x + var0.z * var0.z;
            }

            double var7;
            label226: {
               var7 = var10002;
               double var55;
               var10001 = (var55 = var46 - 0.001) == 0.0 ? 0 : (var55 < 0.0 ? -1 : 1);
               if (var6 != 0) {
                  if (var10001 > 0) {
                     var10001 = 2 ^ 3;
                     var10003 = 2 ^ 3;
                     break label226;
                  }

                  var10001 = 0;
               }

               boolean var48 = true;
            }

            int var9 = var10001;
            double var10 = 0.0;
            double var12 = 0.0;
            if (var9 != 0) {
               double var14 = Math.sqrt(var7);
               var10 = var0.x / var14;
               var12 = var0.z / var14;
            }

            AABB var40 = LivingEntity.getBoundingBox();
            AABB var15 = AABB.c(Vec3.d(LivingEntity.position()));
            var0 = var0;

            Object var10005;
            label216: {
               try {
                  int var10007 = 1;
                  int var17 = 0;

                  while (var17 < var3) {
                     var10005 = var0;
                     if (var6 == 0) {
                        return var0;
                     }

                     if (var6 != 0) {
                        if (Vec3.lengthSqr() < 1.0E-5) {
                           break label216;
                        }

                        LivingEntity.setBoundingBox(var15);
                        IMixinEntity.callCollide(var0);
                     }

                     Vec3 var16;
                     Vec3 var18;
                     label192: {
                        var18 = var0;
                        var16 = Vec3.e(var18);
                        var15 = AABB.c(var18);
                        double var56;
                        var10007 = (var56 = var18.y - var0.y) == 0.0 ? 0 : (var56 < 0.0 ? -1 : 1);
                        label191:
                        if (var6 != 0) {
                           if (var10007 != 0) {
                              double var57;
                              var10007 = (var57 = var0.y - 0.0) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1);
                              if (var6 == 0) {
                                 break label191;
                              }

                              if (var10007 < 0) {
                                 var10007 = 5 >> 2;
                                 int var10009 = 5 >> 2;
                                 break label192;
                              }
                           }

                           var10007 = 0;
                        }

                        boolean var54 = true;
                     }

                     int var19;
                     double var23;
                     double var25;
                     double var27;
                     double var29;
                     BlockState var52;
                     label210: {
                        var19 = var10007;
                        BlockPos var20;
                        BlockPos var51 = var20 = BlockPos.a(var16.x, var15.minY, var16.z);
                        var7 = var18.x;
                        Object var21 = var18.y;
                        var23 = var18.z;
                        GlobalsImpl3.member_0190(var51);
                        ClientLevel var10008 = BlockState.a(class_2246.COBWEB);
                        if (var6 != 0) {
                           if (var10008 != false) {
                              var7 *= 0.25;
                              var21 *= 0.05;
                              var23 *= 0.25;
                              var27 = 1.0;
                              var29 = 0.0;
                              var25 = 1.0;
                              var52 = (BlockState)var21;
                              break label210;
                           }

                           var10008 = Globals.mc.level;
                           ClientLevel.getFluidState(var20);
                           FluidState.isEmpty();
                        }

                        if (var10008 == false) {
                           var25 = 0.8;
                           var27 = 0.8;
                           var29 = 0.02;
                           var52 = (BlockState)var21;
                        } else {
                           var27 = 0.98;
                           var29 = 0.08;
                           if (var19 != 0) {
                              var52 = GlobalsImpl3.member_0190(BlockPos.a(var16.x, var15.minY - 0.1, var16.z));
                              BlockState.getBlock();
                              var25 = Block.getFriction() * 0.91;
                           } else {
                              var25 = 0.91;
                              var52 = (BlockState)var21;
                           }
                        }
                     }

                     double var42 = (var52 - var29) * var27;
                     var7 *= var25;
                     var23 *= var25;
                     label204:
                     if (var6 != 0) {
                        if (var9 != 0) {
                           double var31 = var19 != 0 ? 0.1 : 0.02;
                           var7 += var10 * var31;
                           double var53 = var23 + var12 * var31;
                           if (var6 != 0) {
                              var23 = var53;
                              var53 = var19 != 0 ? 0.28 : 0.25;
                           }

                           var25 = var53;
                           if (var6 == 0) {
                              break label204;
                           }

                           if ((var27 = Math.sqrt(var7 * var7 + var23 * var23)) > var25) {
                              var7 = var7 / var27 * var25;
                              var23 = var23 / var27 * var25;
                           }
                        }

                        var17++;
                        var0 = new Vec3(var7, var42, var23);
                     }

                     if (var6 == 0) {
                        break;
                     }
                  }
               } catch (Throwable var34) {
                  LivingEntity.setBoundingBox(var40);
                  throw var2;
               }

               var10005 = var2;
            }

            LivingEntity.setBoundingBox(var40);
            return (Vec3)var10005;
         }

         var10000 = var1;
      }

      return var10000;
   }

   public static Vec3 member_03CD(Vec3 var0, LivingEntity var1, int var2) {
      LivingEntity var12 = var1;
      Vec3 var10002 = LivingEntity.getDeltaMovement();
      int var9 = var2;
      LivingEntity var10 = var12;
      Vec3 var11 = var10002;
      return member_01B1((Vec3)var12, var11, var10, var9);
   }

   public static Vec3 Rusherhack$99(LivingEntity var0, int var1) {
      int var10 = var1;
      LivingEntity var11 = var0;
      Vec3 var10001 = LivingEntity.position();
      int var8 = var10;
      LivingEntity var9 = var11;
      return member_03CD(var10001, var9, var8);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
