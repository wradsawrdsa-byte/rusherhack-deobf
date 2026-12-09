package org.rusherhack.client.api.utils;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.utils.MathUtils;

public final class EntityUtils implements Globals {
   public static String getNameForEntity(Entity var0) {
      String var3 = ItemUtils.member_04AF();
      if (var0 instanceof ItemEntity var4) {
         Entity.getName();
         String var6 = Component.getString();
         ItemEntity.getItem();
         int var7;
         int var10004 = var7 = ItemStack.getCount();
         int var10005 = 5 >> 2;
         int var10007 = 5 >> 2;
         if (var10004 > var10005) {
            var6 = var6 + " x" + var7;
         }

         return var6;
      } else {
         Entity.getName();
         return Component.getString();
      }
   }

   public static Vec3 interpolateEntityVec(Entity var0, float var1) {
      float var9 = var1;
      Entity var11 = var0;
      float var8 = var9;
      double[] var10 = interpolateEntityPosition(var11, var8);
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      double var10002 = var10[var10003];
      int var10006 = 5 >> 2;
      double var12 = var10[5 >> 2];
      boolean var10007 = true;
      return new Vec3(var10002, var12, var10[2]);
   }

   public static double[] interpolateEntityPosition(Entity var0, float var1) {
      String var4 = ItemUtils.member_04AF();
      float var11 = var1;
      Entity var12 = var0;
      if (var12.tickCount == 0) {
         int var10002 = 1;
         double[] var13 = new double[3];
         var10002 = true;
         var10002 = 3 & 4;
         boolean var10004 = true;
         ((Object[])var10002)[var12] = (int)Entity.dP();
         int var18 = 3 & 5;
         ((Object[])(3 & 5))[var12] = (int)Entity.dR();
         boolean var10006 = true;
         ((Object[])2)[var12] = (Object)Entity.dV();
         return var13;
      } else {
         double var5 = MathUtils.interpolate(Entity.dP(), var12.xo, var11);
         double var7 = MathUtils.interpolate(Entity.dR(), var12.yo, var11);
         double var9 = MathUtils.interpolate(Entity.dV(), var12.zo, var11);
         int var10005 = 1;
         double[] var10003 = new double[3];
         var10005 = true;
         var10005 = 3 >> 2;
         int var10007 = 1;
         var10003[var10005] = var5;
         var10007 = 5 >> 2;
         var10003[5 >> 2] = var7;
         boolean var20 = true;
         var10003[2] = var9;
         return var10003;
      }
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
