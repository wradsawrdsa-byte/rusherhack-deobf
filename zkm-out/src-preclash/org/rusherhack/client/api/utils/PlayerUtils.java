package org.rusherhack.client.api.utils;

import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

public final class PlayerUtils implements Globals {
   private static float C_04A7 = 0.0F;
   private static final Map d = new HashMap(13);

   public static PlayerInput getInput(LocalPlayer var0) {
      return var0 == null ? null : new PlayerInput(var0);
   }

   public static double getEntityReach() {
      return LocalPlayer.entityInteractionRange();
   }

   public static double getCurrentSpeed() {
      LocalPlayer var9;
      label29: {
         label31: {
            String var2 = ItemUtils.member_04AF();
            var9 = Globals.mc.player;
            if (var2 == null) {
               if (Globals.mc.player == null) {
                  return 0.0;
               }

               var8 = Globals.mc;
               if (var2 != null) {
                  break label31;
               }

               var9 = Globals.mc.player;
               LocalPlayer.getVehicle();
            }

            if (var9 != null) {
               var9 = Globals.mc.player;
               LocalPlayer.getVehicle();
               break label29;
            }

            var8 = Globals.mc;
         }

         var9 = var8.player;
      }

      LocalPlayer var3 = var9;
      double var4 = Entity.dP() - var3.xOld;
      double var6 = Entity.dV() - var3.zOld;
      return Math.sqrt(var4 * var4 + var6 * var6);
   }

   public static List<ItemStack> getArmorStacks() {
      return getArmorStacks(Globals.mc.player);
   }

   public static double getBlockReach() {
      return LocalPlayer.blockInteractionRange();
   }

   public static double[] getDirectionalSpeed(LocalPlayer var0, float var1, double var2, float var4, float var5) {
      String var8 = ItemUtils.member_04AF();
      float var15 = var4;
      LocalPlayer var17 = var0;
      if (var17 == null) {
         int var24 = 1;
         double[] var20 = new double[2];
         var24 = true;
         var24 = 3 >> 2;
         int var31 = 1;
         var20[var24] = 0.0;
         var31 = 3 >> 1;
         var20[3 >> 1] = 0.0;
         return var20;
      }

      if (var15 != 0.0F) {
         if (var5 > 0.0F) {
            int var10001;
            if (var15 > 0.0F) {
               var10001 = -45;
               boolean var10003 = true;
            } else {
               var10001 = 45;
               boolean var27 = true;
            }

            var1 += var10001;
         } else if (var5 < 0.0F) {
            int var21;
            if (var15 > 0.0F) {
               var21 = 45;
               boolean var28 = true;
            } else {
               var21 = -45;
               boolean var29 = true;
            }

            var1 += var21;
         }

         var5 = 0.0F;
         var15 = var15 > 0.0F ? 1.0F : -1.0F;
      }

      double var9;
      double var11 = Math.cos(var9 = Math.toRadians(var1 + 90.0F));
      var9 = Math.sin(var9);
      double var13 = var15 * var2 * var11 + var5 * var2 * var9;
      var2 = var15 * var2 * var9 - var5 * var2 * var11;
      int var10002 = 1;
      double[] var19 = new double[2];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var19[var10002] = var13;
      var10004 = 3 >> 1;
      var19[3 >> 1] = var2;
      return var19;
   }

   public static void setFallDistance(float var0) {
      double var7 = var0;
      Globals.mc.player.fallDistance = var7;
      C_04A7 = var0;
   }

   public static PlayerInput getInput() {
      return new PlayerInput(Globals.mc.player);
   }

   @Subscribe(priority = -999)
   private static void member_00D1(EventMove var0) {
      String var3 = ItemUtils.member_04AF();
      if (var3 == null) {
         label27:
         if (EventMove.getY() < 0.0) {
            LocalPlayer var10002 = LocalPlayer.onGround();
            if (var3 == null) {
               if (var10002 != false) {
                  break label27;
               }

               var10002 = Globals.mc.player;
               LocalPlayer.isFallFlying();
            }

            if (var10002 == false) {
               C_04A7 = var0 - (float)EventMove.getY();
               return;
            }
         }

         C_04A7 = 0.0F;
      }
   }

   public static float getFallDistance() {
      return C_04A7;
   }

   public static List<ItemStack> getArmorStacks(LivingEntity var0) {
      if (var0 == null) {
         return List.of();
      }

      int var10002 = 1;
      ItemStack[] var10000 = new ItemStack[4];
      var10002 = true;
      var10002 = 2 & 5;
      boolean var10004 = true;
      ((Object[])var10002)[var0] = (int)LivingEntity.getItemBySlot(EquipmentSlot.HEAD);
      int var10005 = 2 ^ 3;
      ((Object[])(2 ^ 3))[var0] = (int)LivingEntity.getItemBySlot(EquipmentSlot.CHEST);
      boolean var10006 = true;
      ((Object[])2)[var0] = (Object)LivingEntity.getItemBySlot(EquipmentSlot.LEGS);
      boolean var10007 = true;
      ((Object[])3)[var0] = (Object)LivingEntity.getItemBySlot(EquipmentSlot.FEET);
      return Lists.newArrayList(var10000);
   }

   public static double[] getDirectionalSpeed(float var0, double var1) {
      double var9 = var1;
      float var11 = var0;
      return getDirectionalSpeed(Globals.mc.player, var11, var9);
   }

   public static BlockPos getEyeBlockPos() {
      new BlockPos();
      Object var10003 = LocalPlayer.getBlockX();
      this(Mth.floor(LocalPlayer.getEyeY()), (int)Globals.mc.player, LocalPlayer.getBlockZ());
      return (BlockPos)var10003;
   }

   @Deprecated(forRemoval = true)
   public static boolean hasHorizontalInput() {
      String var2 = ItemUtils.member_04AF();
      PlayerInput var3;
      if ((var3 = getInput()) == null) {
         int var10000 = 2 & 5;
         boolean var10002 = true;
         return (var10000 != 0);
      } else {
         return PlayerInput.hasHorizontalInput();
      }
   }

   public static boolean isStuck() {
      String var2 = ItemUtils.member_04AF();
      IMixinEntity.getStuckSpeedMultiplier();
      if (!Vec3.equals(Vec3.ZERO)) {
         int var3 = 3 & 5;
         return true & true;
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   public static double[] getDirectionalSpeed(LocalPlayer var0, float var1, double var2) {
      LocalPlayer var6 = var0;
      PlayerInput var16 = getInput(var6);
      double var10004 = (double)PlayerInput.y();
      float var11 = PlayerInput.x();
      PlayerInput var12 = var16;
      double var13 = var10004;
      PlayerInput var15 = var16;
      return getDirectionalSpeed((LocalPlayer)var2, (float)var15, var13, (float)var12, var11);
   }

   public static double[] getDirectionalSpeed(double var0) {
      LocalPlayer var10001 = Globals.mc.player;
      float var10002 = LocalPlayer.getYRot();
      double var8 = var0;
      float var10 = var10002;
      return getDirectionalSpeed(var10001, var10, var8);
   }

   static {
      Setting[] var10000 = new Setting[5];
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
