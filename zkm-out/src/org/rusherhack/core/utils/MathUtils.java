package org.rusherhack.core.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.IdentifierException;

public final class MathUtils {
   public static long clamp(long var0, long var2, long var4) {
      int var8 = Timer.method_040F();
      if (var0 < var2) {
         return var2;
      } else {
         return var0 > var4 ? var4 : var0;
      }
   }

   public static int clamp(int var0, int var1, int var2) {
      int var5 = Timer.method_040F();
      int var6 = var2;
      var2 = var0;
      if (var2 < var1) {
         return var1;
      } else {
         return var2 > var6 ? var6 : var2;
      }
   }

   public static double round(double var0, double var2) {
      return Math.round(var0 / var2) * var2;
   }

   public static double[] calculateIntersection(double[] var0, double[] var1) {
      double[] var19 = var1;
      var1 = var0;
      int var10004 = 1;
      double var10001 = var1[3];
      int var10005 = 3 >> 1;
      double var5 = var10001 - var1[3 >> 1];
      int var26 = 3 ^ 3;
      boolean var10003 = true;
      double var21 = var1[var26];
      var10004 = true;
      double var7 = var21 - var1[2];
      int var10002 = 3 ^ 3;
      var10004 = true;
      var21 = var5 * var1[var10002];
      var10005 = 3 & 5;
      double var9 = var21 + var7 * var1[3 & 5];
      var10003 = true;
      var10001 = var19[3];
      var10005 = 4 ^ 5;
      double var11 = var10001 - var19[4 ^ 5];
      int var28 = 5 >> 3;
      var10003 = true;
      var21 = var19[var28];
      var10004 = true;
      double var13 = var21 - var19[2];
      var10002 = 3 >> 2;
      var10004 = true;
      var21 = var11 * var19[var10002];
      var10005 = 2 ^ 3;
      double var15 = var21 + var13 * var19[2 ^ 3];
      Timer.member_01AB();
      double var17 = var5 * var13 - var11 * var7;
      int var30 = 1;
      double[] var25 = new double[2];
      var30 = true;
      var30 = 3 >> 2;
      var10004 = true;
      var25[var30] = (var13 * var9 - var7 * var15) / var17;
      var10004 = 3 >> 1;
      var25[3 >> 1] = (var5 * var15 - var11 * var9) / var17;
      return var25;
   }

   public static double round(double var0, int var2) {
      if (var2 < 0) {
         return var0;
      }

      new BigDecimal(var0);
      BigDecimal.setScale(var2, RoundingMode.HALF_UP);
      return BigDecimal.doubleValue();
   }

   public static double interpolate(double var0, double var2, double var4) {
      return var2 + (var0 - var2) * var4;
   }

   public static double distance(double var0, double var2, double var4, double var6, double var8, double var10) {
      var6 = var0 - var6;
      var2 -= var8;
      var4 -= var10;
      return Math.sqrt(var6 * var6 + var2 * var2 + var4 * var4);
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 5 << 4 ^ 3 << (3 & 5);
      int var10001 = 4 << 3 ^ 3 ^ 5;
      int var10002 = 3 << 3 ^ 4;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (5 >> 2);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public static double clamp(double var0, double var2, double var4) {
      int var8 = Timer.method_040F();
      if (var0 < var2) {
         return var2;
      } else {
         return var0 > var4 ? var4 : var0;
      }
   }

   public static float hypot(float var0, float var1) {
      float var2 = var1;
      var1 = var0;
      return (float)Math.sqrt(var1 * var1 + var2 * var2);
   }

   public static float clamp(float var0, float var1, float var2) {
      int var5 = Timer.method_040F();
      float var6 = var2;
      var2 = var0;
      if (var2 < var1) {
         return var1;
      } else {
         return var2 > var6 ? var6 : var2;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
