package org.rusherhack.client.api.utils.objects;

import net.minecraft.IdentifierException;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.utils.MathUtils;

public final class Scrollbar {
   private double member_0164;
   private final Animation field_0276;
   private double member_01E7;

   public double getRenderHeight(double var1, double var3, double var5) {
      var1 /= var3;
      return var5 * var1;
   }

   public void scroll(double var1) {
      int var10004 = 4 ^ 5;
      scroll(var1, true ^ true);
   }

   public Scrollbar(Animation var1) {
      Animation var12 = var1;
      Scrollbar var13 = this;
      super();
      double var8 = 0.0;
      var13.member_01E7 = var8;
      double var10 = 0.0;
      var13.member_0164 = var10;
      var13.field_0276 = var12;
   }

   public void scroll(double var1, boolean var3) {
      String var6 = PlayerInput.member_0555();
      boolean var17 = var3;
      Scrollbar var18 = this;
      if (var17) {
         double var11 = var18.member_0164 + var1;
         var18.member_0164 = var11;
         Animation.restart();
         Animation.play();
      } else {
         double var13 = var18.member_01E7 + var1;
         var18.member_01E7 = var13;
         double var15 = var18.member_01E7;
         var18.member_0164 = var15;
      }
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 5 << 3 ^ 3;
      int var10001 = (2 ^ 5) << 3 ^ 4;
      int var10002 = 4 << 4 ^ (2 ^ 5) << (3 >> 1);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (3 >> 1);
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

   public double getScrollOffset() {
      return this.member_01E7;
   }

   public void update() {
      Object var10001 = this.member_0164;
      double var7 = MathUtils.interpolate(this.member_01E7, (double)this.field_0276, Animation.get());
      ((Scrollbar)var10001).member_01E7 = var7;
   }

   public void clamp(boolean var1, double var2, double var4) {
      boolean var21 = var1;
      Scrollbar var22 = this;
      PlayerInput.member_0555();
      double var9 = MathUtils.clamp(var22.member_0164, var2, var4);
      if (var21) {
         double var15 = var9;
         var22.member_0164 = var15;
         double var17 = MathUtils.clamp(var22.member_01E7, var2, var4);
         var22.member_01E7 = var17;
      } else {
         double var19 = MathUtils.interpolate(var9, var22.member_0164, 0.15);
         var22.member_0164 = var19;
      }
   }

   public void setScrollOffset(double var1) {
      double var9 = var1;
      this.member_0164 = var9;
   }

   public double getRenderOffset(double var1, double var3) {
      return getRenderOffset(var1, var3, var1);
   }

   public double getRenderHeight(double var1, double var3) {
      return getRenderHeight(var1, var3, var1);
   }

   public double getRenderOffset(double var1, double var3, double var5) {
      var3 = var1 / var3;
      var3 = this.member_01E7 * var3;
      var1 = var5 / var1;
      return var3 * var1;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
