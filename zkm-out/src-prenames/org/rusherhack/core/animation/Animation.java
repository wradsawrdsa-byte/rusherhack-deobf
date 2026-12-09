package org.rusherhack.core.animation;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.core.utils.MathUtils;

public final class Animation {
   private boolean P;
   private boolean м;
   private long ϔ;
   private double Ƚ;
   private boolean Ϫ;
   private long ѿ;
   private long ʍ;
   private Easing Ԏ;
   private static String[] ҁ;
   private static final Map d = new HashMap(13);

   public Animation restart() {
      long var7 = System.nanoTime();
      this.ʍ = var7;
      long var9 = 0L;
      this.ѿ = var9;
      return this;
   }

   public Animation play() {
      int var7 = 5 >> 2;
      this.Ϫ = (var7 != 0);
      long var8 = System.nanoTime();
      this.ʍ = var8;
      return this;
   }

   public Animation setDirection(boolean var1) {
      boolean var9 = var1;
      Animation var10 = this;
      boolean var8 = var9;
      var10.м = var8;
      return var10;
   }

   public boolean isReversed() {
      return this.м;
   }

   public double get() {
      String[] var3 = λ();
      Animation var10000 = this;
      if (var3 != null) {
         if (this.Ϫ) {
            long var4 = System.nanoTime() - this.ʍ;
            int var22 = this.м;
            if (var3 != null) {
               if (this.м) {
                  var4 *= -1L;
               }

               long var10 = this.ѿ + var4;
               this.ѿ = var10;
               long var26;
               var22 = (var26 = this.ѿ - this.ϔ) == 0L ? 0 : (var26 < 0L ? -1 : 1);
            }

            label60: {
               label59: {
                  label67: {
                     label57:
                     if (var3 != null) {
                        if (var22 < 0) {
                           long var27;
                           var22 = (var27 = this.ѿ - 0L) == 0L ? 0 : (var27 < 0L ? -1 : 1);
                           if (var3 == null) {
                              break label57;
                           }

                           if (var22 > 0) {
                              break label59;
                           }
                        }

                        var10000 = this;
                        if (var3 == null) {
                           break label67;
                        }

                        var22 = this.P;
                     }

                     if (var22 != 0) {
                        var10000 = this;
                        long var12 = 0L;
                        this.ѿ = var12;
                        break label60;
                     }

                     var10000 = this;
                  }

                  int var10001 = 3 & 4;
                  long var14 = MathUtils.clamp(this.ѿ, 0L, this.ϔ);
                  this.ѿ = var14;
                  boolean var10003 = true;
                  int var16 = var10001;
                  var10000.Ϫ = (var16 != 0);
               }

               var10000 = this;
            }

            double var21 = (double)var10000.ѿ / this.ϔ;
            Easing var10002 = this.Ԏ;
            Double var25 = Easing.apply(var21);
            double var17 = Double.doubleValue();
            ((Animation)var25).Ƚ = var17;
            long var19 = System.nanoTime();
            ((Animation)var10002).ʍ = var19;
         }

         var10000 = this;
      }

      return var10000.Ƚ;
   }

   public Animation setDuration(long var1) {
      long var9 = var1 * 1000000L;
      this.ϔ = var9;
      return this;
   }

   public boolean isPlaying() {
      return this.Ϫ;
   }

   public Animation() {
      λ();
      int var10010 = 3 >> 2;
      int var10012 = 5 >> 3;
      int var10014 = 5 >> 3;
      super();
      Easing var8 = Easing.LINEAR;
      this.Ԏ = var8;
      boolean var10016 = true;
      int var9 = var10014;
      this.Ϫ = (var9 != 0);
      boolean var21 = true;
      int var10 = var10012;
      this.м = (var10 != 0);
      boolean var20 = true;
      int var11 = var10010;
      this.P = (var11 != 0);
      long var12 = 0L;
      this.ϔ = var12;
      long var14 = 0L;
      this.ʍ = var14;
      long var16 = 0L;
      this.ѿ = var16;
      double var18 = 0.0;
      this.Ƚ = var18;
   }

   public Animation setLoop(boolean var1) {
      boolean var9 = var1;
      Animation var10 = this;
      boolean var8 = var9;
      var10.P = var8;
      return var10;
   }

   public Animation(Easing var1, long var2) {
      Easing var26 = var1;
      Animation var27 = this;
      λ();
      int var10014 = 3 >> 2;
      int var10016 = 3 ^ 3;
      int var10018 = 3 ^ 3;
      super();
      Easing var11 = Easing.LINEAR;
      var27.Ԏ = var11;
      boolean var10020 = true;
      int var12 = var10018;
      var27.Ϫ = (var12 != 0);
      boolean var29 = true;
      int var13 = var10016;
      var27.м = (var13 != 0);
      boolean var28 = true;
      int var14 = var10014;
      var27.P = (var14 != 0);
      long var15 = 0L;
      var27.ϔ = var15;
      long var17 = 0L;
      var27.ʍ = var17;
      long var19 = 0L;
      var27.ѿ = var19;
      double var21 = 0.0;
      var27.Ƚ = var21;
      Easing var23 = var26;
      var27.Ԏ = var23;
      long var24 = var2 * 1000000L;
      var27.ϔ = var24;
   }

   public Animation setTween(Easing var1) {
      Easing var9 = var1;
      Animation var10 = this;
      Easing var8 = var9;
      var10.Ԏ = var8;
      return var10;
   }

   public Animation reverse() {
      String[] var3 = λ();
      int var10001;
      if (!this.м) {
         var10001 = 4 ^ 5;
         int var10003 = 4 ^ 5;
      } else {
         var10001 = 0;
         boolean var9 = true;
      }

      int var8 = var10001;
      this.м = (var8 != 0);
      return this;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 2 << 3;
      int var10001 = 3 << 3 ^ 5;
      int var10002 = (3 ^ 5) << 4 ^ (3 & 5) << (3 & 5);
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

   public static void Ϣ(String[] var0) {
      ҁ = var0;
   }

   public static String[] λ() {
      return ҁ;
   }

   static {
      String[] var10000 = new String[3];
      Ϣ(var10000);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
