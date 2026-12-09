package org.rusherhack.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.ClipContext;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.phys.HitResult.class_240;
import net.minecraft.world.level.ClipContext.class_242;
import net.minecraft.world.level.ClipContext.class_3960;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinThrowableProjectile;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.keyCodec;
import org.rusherhack.core.setting.Setting;

public final class GlobalsImpl10 implements Globals {
   private static final Map d = new HashMap(13);

   public static Rusherhack$48 method_049D(LivingEntity var0, int var1) {
      float var22 = Mth.cos(-LivingEntity.getYRot() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = Mth.sin(-LivingEntity.getYRot() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = -Mth.cos(-LivingEntity.getXRot() * (float) (Math.PI / 180.0));
      float var8 = Mth.sin(-LivingEntity.getXRot() * (float) (Math.PI / 180.0));
      Minecraft.getDeltaTracker();
      int var10009 = 3 & 5;
      LivingEntity.getEyePosition(DeltaTracker.getGameTimeDeltaPartialTick(true & true));
      Vec3 var9 = Vec3.subtract(var6 * 0.3, 0.0, var22 * 0.3);
      Vec3 var23 = new Vec3(-var6, Mth.a(-(var8 / var7), -5.0F, 5.0F), -var22);
      GlobalsImpl11.member_0132();
      Vec3 var24 = Vec3.scale(var23 / Vec3.length() + 0.5);
      double var4 = 0.6;
      ArrayList var26 = new ArrayList();
      List.add(Vec3.e(Vec3.multiply(0.25, 0.25, 0.25)));
      HitResult var27 = null;
      FishingHook var28 = new FishingHook(EntityType.FISHING_BOBBER, Globals.mc.level);
      Object var10014 = 3 & 4;
      boolean var10016 = true;
      Object var10 = var10014;
      Rusherhack$48 var10013 = (Rusherhack$48)var10;

      while (var10013 < var1) {
         BlockPos var11 = WorldUtils.getBlockPos(var9);
         var10013 = Globals.mc.level;
         FluidState var12 = ClientLevel.getFluidState(var11);
         float var13 = 0.0F;
         int var10015 = FluidState.a(FluidTags.WATER);
         if (var4 != false) {
            if (var10015 != 0) {
               BlockPos var20 = var11;
               var13 = FluidState.getHeight(Globals.mc.level, var20);
            }

            float var32;
            var10015 = (var32 = var13 - 0.0F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
         }

         if (var10015 > 0) {
            double var14;
            label59: {
               double var30 = var9.y + var24.y;
               double var31 = Math.abs(var14 = var11 - BlockPos.getY() - var13);
               double var10017 = 0.01;
               if (var4 != false) {
                  if (!(var31 < 0.01)) {
                     break label59;
                  }

                  var31 = var14;
                  var10017 = Math.signum(var14) * 0.1;
               }

               var14 = var31 + var10017;
            }

            var24 = new Vec3(var24.x * 0.9, var24.y - var14 * 0.5 * 0.2, var24.z * 0.9);
         }

         FishingHook.b(var9);
         FishingHook.k((Vec3)var28);
         Predicate var21 = var0x -> {
            int var3 = GlobalsImpl11.member_0132();
            boolean var10001 = Entity.canBeHitByProjectile();
            if (var3 != 0) {
               label30:
               if (!var10001) {
                  boolean var10002 = Entity.isAlive();
                  if (var3 != 0) {
                     if (var10002) {
                        var10002 = var0x instanceof ItemEntity;
                        if (var3 == 0) {
                           return var10002;
                        }

                        if (var10002) {
                           break label30;
                        }
                     }

                     var10002 = false;
                     boolean var10004 = true;
                  }

                  return var10002;
               }

               var10001 = true;
               boolean var10003 = true;
            }

            return var10001;
         };
         var27 = ProjectileUtil.a((Entity)var24, var21);
         if (HitResult.getType() != class_240.MISS) {
            List.add(HitResult.getLocation());
            return new Rusherhack$48(var26, var27);
         }

         var9 = Vec3.e(var24);
         boolean var10020 = FluidState.a(FluidTags.WATER);
         if (var4 != false) {
            if (!var10020) {
               Vec3 var25 = Vec3.add(0.0, -0.03, 0.0);
            }

            var24 = Vec3.scale(0.92);
            var10++;
            List.add(var9);
         }
      }

      var10013 = new Rusherhack$48(var26, var27);
      if (var4 == false) {
         Setting.member_01EC(!Setting.ResizeableWindowImpl3());
      }

      return var10013;
   }

   public static Rusherhack$48 member_0437(Projectile var0, int var1) {
      double var5;
      C_0257 var7;
      label22: {
         Projectile var8 = var0;
         int var10000 = GlobalsImpl11.member_0132();
         var5 = 0.0;
         var7 = C_0257.OTHER;
         int var4 = var10000;
         boolean var21 = var8 instanceof ThrowableProjectile;
         if (var4 != 0) {
            if (var21) {
               var0 = (ThrowableProjectile)var8;
               var5 = IMixinThrowableProjectile.invokeGetGravity();
               var7 = C_0257.THROWN_ITEM;
               break label22;
            }

            var21 = var8 instanceof Arrow;
         }

         if (var21) {
            var5 = 0.05;
         }
      }

      Vec3 var20 = Projectile.position();
      Vec3 var9 = Projectile.getDeltaMovement();
      C_0257 var14 = var7;
      double var15 = var5;
      int var17 = var1;
      Vec3 var18 = var9;
      return member_00E7(var20, var18, var17, var15, var14);
   }

   public static Rusherhack$48 C_045C(LivingEntity var0, boolean var1, int var2) {
      int var5 = GlobalsImpl11.field_054E();
      LivingEntity var12 = var0;
      boolean var25 = var1;
      Rusherhack$27 var33;
      Rusherhack$27 var10000 = var33 = member_019A(var12, var25);
      if (var5 == 0) {
         if (var10000 == null) {
            return null;
         }

         var10000 = var33;
      }

      if (var10000.Module_B2AB97 == C_0257.FISHING_HOOK) {
         int var26 = var2;
         return method_049D(var12, var26);
      }

      double var7;
      double var9;
      float var11;
      float var13;
      label42: {
         label41: {
            Minecraft.getDeltaTracker();
            int var10004 = 3 >> 1;
            float var6 = DeltaTracker.getGameTimeDeltaPartialTick((3 >> 1 != 0));
            Vec3 var34 = LivingEntity.getEyePosition(var6);
            var7 = var33.member_04CE;
            var9 = var33.member_048D;
            var11 = var33.member_01C4;
            if (var5 == 0 && var12 instanceof LocalPlayer) {
               if (var5 != 0) {
                  break label41;
               }

               if (keyCodec.RusherhackImpl10()) {
                  break label41;
               }
            }

            var32 = LivingEntity.getYRot();
            var13 = LivingEntity.getXRot();
            break label42;
         }

         float[] var37 = keyCodec.member_038F();
         int var10006 = 3 ^ 3;
         boolean var10008 = true;
         var32 = var37[var10006];
         int var10007 = 4 ^ 5;
         var13 = var37[4 ^ 5];
      }

      Vec3 var14 = new Vec3(
         Math.cos(var32 / 180.0F * (float) Math.PI) * 0.20000000298023224, 0.1, Math.sin(var32 / 180.0F * (float) Math.PI) * 0.20000000298023224
      );
      Vec3 var35 = Vec3.d(var14);
      double var15 = -Math.sin(var32 * (Math.PI / 180.0)) * Math.cos(var13 * (Math.PI / 180.0));
      double var17 = -Math.sin((var13 + var11) * (float) (Math.PI / 180.0));
      double var19 = Math.cos(var32 * (Math.PI / 180.0)) * Math.cos(var13 * (Math.PI / 180.0));
      new Vec3(var15, var17, var19);
      Vec3.normalize();
      Vec3 var36 = Vec3.scale(var9);
      C_0257 var27 = var33.Module_B2AB97;
      double var28 = var7;
      int var30 = var2;
      Vec3 var31 = var36;
      return member_00E7(var35, var31, var30, var28, var27);
   }

   private static Rusherhack$27 member_019A(LivingEntity var0, boolean var1) {
      LivingEntity var14 = var0;
      Object var10000 = GlobalsImpl11.field_054E();
      float var9 = 0.0F;
      Object var4 = var10000;
      InteractionHand[] var11;
      int var12 = (var11 = InteractionHand.values()).length;
      var10000 = 3 ^ 3;
      boolean var10002 = true;
      LivingEntity var13 = (LivingEntity)var10000;

      double var5;
      double var7;
      C_0257 var10;
      while (true) {
         if (!(var10000 < var12)) {
            return null;
         }

         label293: {
            DataComponentGetter var10001;
            label284: {
               InteractionHand var21 = var11[var13];
               var10000 = var14;
               if (var4 == 0 && LivingEntity.equals(Globals.mc.player) && var21 == InteractionHand.OFF_HAND) {
                  var10001 = Globals.mc.player;
                  ItemStack var24 = LocalPlayer.getMainHandItem();
                  if (var4 != 0) {
                     break label284;
                  }

                  HitResult var20 = Globals.mc.hitResult;
                  if (GlobalsImpl7.EventImpl8(var24, var20) && var4 == 0) {
                     break label293;
                  }
               }

               var10001 = LivingEntity.getItemInHand(var21);
            }

            DataComponentGetter var22 = var10001;
            DataComponentGetter var25 = ItemStack.a(class_1802.BOW);
            ChargedProjectiles var15;
            if (var4 == 0) {
               if (var25 != false) {
                  label268: {
                     var15 = 1.0F;
                     Object var10003 = LivingEntity.isUsingItem();
                     if (var4 == 0) {
                        if (var10003 != 0) {
                           var15 = BowItem.getPowerForTime(LivingEntity.gd());
                           if (var4 == 0) {
                              break label268;
                           }
                        }

                        var10003 = var1;
                     }

                     if (var10003 != 0 && var4 == 0) {
                        break label293;
                     }
                  }

                  var5 = 0.05;
                  var7 = (double)var15 * 3.0;
                  var10 = C_0257.OTHER;
                  if (var4 == 0) {
                     break;
                  }
               }

               var25 = var22;
               ItemStack.a(class_1802.CROSSBOW);
            }

            if (var4 == 0) {
               if (var25 != false) {
                  Object var28;
                  label252: {
                     label251: {
                        var10002 = (boolean)var1;
                        if (var4 == 0) {
                           if (var1 == 0) {
                              break label251;
                           }

                           var28 = var4;
                           if (var4 != false) {
                              break label252;
                           }

                           var10002 = CrossbowItem.isCharged((ItemStack)var22);
                        }

                        if (var10002 == 0 && var4 == 0) {
                           break label293;
                        }
                     }

                     var28 = ItemStack.get(DataComponents.CHARGED_PROJECTILES);
                  }

                  var5 = (var4 != false || (var15 = (ChargedProjectiles)var28) != null) && ChargedProjectiles.contains(class_1802.FIREWORK_ROCKET) ? 0.0 : 0.05;
                  var7 = (var4 != false || var15 != null) && ChargedProjectiles.contains(class_1802.FIREWORK_ROCKET) ? 1.600000023841858 : 3.1500000953674316;
                  var10 = C_0257.OTHER;
                  if (var4 == false) {
                     break;
                  }
               }

               var25 = var22;
               ItemStack.a(class_1802.TRIDENT);
            }

            label219:
            if (var4 == 0) {
               if (var25 != false) {
                  var25 = GlobalsImpl14.C_03B5((ItemStack)var22);
                  if (var4 != 0) {
                     break label219;
                  }

                  if (var25 == false) {
                     label213: {
                        LivingEntity var27 = (LivingEntity)var1;
                        if (var4 == false) {
                           if (var1 == 0) {
                              break label213;
                           }

                           var27 = var14;
                           LivingEntity.gd();
                        }

                        boolean var10005 = true;
                        if (var27 < 10 && var4 == false) {
                           break label293;
                        }
                     }

                     var5 = 0.05;
                     var7 = 2.5;
                     var10 = C_0257.OTHER;
                     if (var4 == false) {
                        break;
                     }
                  }
               }

               var25 = var22;
               ItemStack.a(class_1802.EXPERIENCE_BOTTLE);
            }

            if (var4 == 0) {
               if (var25 != false) {
                  var5 = 0.07;
                  var7 = 0.7;
                  var9 = -20.0F;
                  var10 = C_0257.THROWN_ITEM;
                  if (var4 == false) {
                     break;
                  }
               }

               var25 = var22;
               ItemStack.a(class_1802.SPLASH_POTION);
            }

            label201: {
               label200: {
                  label297: {
                     if (var4 == 0) {
                        if (var25 != false) {
                           break label297;
                        }

                        var25 = var22;
                        ItemStack.a(class_1802.LINGERING_POTION);
                     }

                     if (var4 != false) {
                        break label201;
                     }

                     if (var25 == false) {
                        break label200;
                     }
                  }

                  var5 = 0.05;
                  var7 = 0.5;
                  var9 = -20.0F;
                  var10 = C_0257.THROWN_ITEM;
                  if (var4 == false) {
                     break;
                  }
               }

               var25 = var22;
               ItemStack.a(class_1802.SNOWBALL);
            }

            label188: {
               label187: {
                  label298: {
                     if (var4 == false) {
                        if (var25 != false) {
                           break label298;
                        }

                        var25 = var22;
                        ItemStack.a(class_1802.EGG);
                     }

                     if (var4 == false) {
                        if (var25 != false) {
                           break label298;
                        }

                        var25 = var22;
                        ItemStack.a(class_1802.ENDER_PEARL);
                     }

                     if (var4 != false) {
                        break label188;
                     }

                     if (var25 == false) {
                        break label187;
                     }
                  }

                  var5 = 0.03;
                  var7 = 1.5;
                  var10 = C_0257.THROWN_ITEM;
                  if (var4 == false) {
                     break;
                  }
               }

               var25 = var22;
               ItemStack.a(class_1802.FISHING_ROD);
            }

            if (var4 != false) {
               continue;
            }

            if (var25 != false) {
               var5 = 0.03;
               var7 = 0.3;
               var10 = C_0257.FISHING_HOOK;
               break;
            }
         }

         var13++;
      }

      return new Rusherhack$27(var5, var7, var9, var10);
   }

   private static Rusherhack$48 member_00E7(Vec3 var0, Vec3 var1, int var2, double var3, C_0257 var5) {
      Vec3 var24 = var1;
      var1 = var0;
      GlobalsImpl11.field_054E();
      ArrayList var9 = new ArrayList();
      List.add(Vec3.e(Vec3.multiply(0.25, 0.25, 0.25)));
      HitResult var10 = null;
      Vec3 var8 = var24;
      double var30;
      LocalPlayer var10003 = (var30 = var3 - 0.0) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
      if (var8 == false) {
         if (var10003 == 0) {
            boolean var10006 = true;
            var2 /= 10;
         }

         var10003 = 0;
         boolean var10005 = true;
      }

      LocalPlayer var11 = var10003;

      while (var10003 < var2) {
         LocalPlayer var12 = Globals.mc.player;
         var10003 = Globals.mc.player;
         LocalPlayer.getBoundingBox();
         AABB.b(var24);
         AABB var13 = AABB.c(1.0, 1.0, 1.0);
         Vec3 var10009 = Vec3.e(var24);
         Predicate var10011 = var0x -> {
            int var3x = GlobalsImpl11.member_0132();
            if (!Entity.isSpectator()) {
               int var4 = 4 ^ 5;
               return true ^ true;
            } else {
               boolean var10003x = true;
               return false;
            }
         };
         double var18 = 1000.0;
         Predicate var20 = var10011;
         AABB var21 = var13;
         Vec3 var22 = var10009;
         Vec3 var23 = var1;
         if (var8 == false && (var10 = ProjectileUtil.a((Entity)var1, var23, var22, var21, var20, var18)) == null) {
            ClipContext var29 = new ClipContext();
            this(var1, Vec3.e(var24), class_3960.COLLIDER, class_242.NONE, Globals.mc.player);
            var10 = ClientLevel.clip(var29);
         }

         if (HitResult.getType() != class_240.MISS) {
            List.add(HitResult.getLocation());
            return new Rusherhack$48(var9, var10);
         }

         var1 = Vec3.e(var24);
         if (var8 == false) {
            if (var5 == C_0257.THROWN_ITEM) {
               BlockPos var27 = WorldUtils.getBlockPos(var1);
               ClientLevel.getFluidState(var27);
               boolean var28 = FluidState.a(FluidTags.WATER);
               var0 = Vec3.scale(var28 ? 0.8 : 0.99);
            }

            var24 = Vec3.add(0.0, -var3, 0.0);
            var11++;
            List.add(var1);
         }
      }

      return new Rusherhack$48(var9, var10);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
