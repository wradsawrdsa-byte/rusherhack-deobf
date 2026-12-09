package org.rusherhack.client.api.ui;

import net.minecraft.class_151;

public abstract class ElementBase {
   private double đ;
   private double Æ;
   private static String ԥ;

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (3 ^ 5) << 4 ^ (2 ^ 5) << (4 ^ 5);
      int var10001 = 2 << 3 ^ 4;
      int var10002 = 4 << 4 ^ 5;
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

   public double getY() {
      return this.đ;
   }

   public void setX(double var1) {
      double var9 = var1;
      this.Æ = var9;
   }

   public abstract double getWidth();

   public void setY(double var1) {
      double var9 = var1;
      this.đ = var9;
   }

   public double getX() {
      return this.Æ;
   }

   public abstract double getHeight();

   public static void ԗ(String var0) {
      ԥ = var0;
   }

   public static String τ() {
      return ԥ;
   }

   static {
      if (τ() == null) {
         ԗ("eWlEt");
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }
}
