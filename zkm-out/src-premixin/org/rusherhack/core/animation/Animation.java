package org.rusherhack.core.animation;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.core.utils.MathUtils;

public final class Animation {
   private boolean gatherChunkSourceStats;
   private boolean C_043C;
   private long Rusherhack$33;
   private double reloadCommand;
   private boolean member_03EA;
   private long member_047F;
   private long member_028D;
   private Easing field_050E;
   private static String[] Module_8EDE0D;
   private static final Map d = new HashMap(13);

   public Animation restart() {
      long var7 = System.nanoTime();
      this.member_028D = var7;
      long var9 = 0L;
      this.member_047F = var9;
      return this;
   }

   public Animation play() {
      int var7 = 5 >> 2;
      this.member_03EA = (var7 != 0);
      long var8 = System.nanoTime();
      this.member_028D = var8;
      return this;
   }

   public Animation setDirection(boolean var1) {
      boolean var9 = var1;
      Animation var10 = this;
      boolean var8 = var9;
      var10.C_043C = var8;
      return var10;
   }

   public boolean isReversed() {
      return this.C_043C;
   }

   public double get() {
      String[] var3 = C_03BB();
      Animation var10000 = this;
      if (var3 != null) {
         if (this.member_03EA) {
            long var4 = System.nanoTime() - this.member_028D;
            int var22 = this.C_043C;
            if (var3 != null) {
               if (this.C_043C) {
                  var4 *= -1L;
               }

               long var10 = this.member_047F + var4;
               this.member_047F = var10;
               long var26;
               var22 = (var26 = this.member_047F - this.Rusherhack$33) == 0L ? 0 : (var26 < 0L ? -1 : 1);
            }

            label60: {
               label59: {
                  label67: {
                     label57:
                     if (var3 != null) {
                        if (var22 < 0) {
                           long var27;
                           var22 = (var27 = this.member_047F - 0L) == 0L ? 0 : (var27 < 0L ? -1 : 1);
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

                        var22 = this.gatherChunkSourceStats;
                     }

                     if (var22 != 0) {
                        var10000 = this;
                        long var12 = 0L;
                        this.member_047F = var12;
                        break label60;
                     }

                     var10000 = this;
                  }

                  int var10001 = 3 & 4;
                  long var14 = MathUtils.clamp(this.member_047F, 0L, this.Rusherhack$33);
                  this.member_047F = var14;
                  boolean var10003 = true;
                  int var16 = var10001;
                  var10000.member_03EA = (var16 != 0);
               }

               var10000 = this;
            }

            double var21 = (double)var10000.member_047F / this.Rusherhack$33;
            Easing var10002 = this.field_050E;
            Double var25 = Easing.apply(var21);
            double var17 = Double.doubleValue();
            ((Animation)var25).reloadCommand = var17;
            long var19 = System.nanoTime();
            ((Animation)var10002).member_028D = var19;
         }

         var10000 = this;
      }

      return var10000.reloadCommand;
   }

   public Animation setDuration(long var1) {
      long var9 = var1 * 1000000L;
      this.Rusherhack$33 = var9;
      return this;
   }

   public boolean isPlaying() {
      return this.member_03EA;
   }

   public Animation() {
      C_03BB();
      int var10010 = 3 >> 2;
      int var10012 = 5 >> 3;
      int var10014 = 5 >> 3;
      super();
      Easing var8 = Easing.LINEAR;
      this.field_050E = var8;
      boolean var10016 = true;
      int var9 = var10014;
      this.member_03EA = (var9 != 0);
      boolean var21 = true;
      int var10 = var10012;
      this.C_043C = (var10 != 0);
      boolean var20 = true;
      int var11 = var10010;
      this.gatherChunkSourceStats = (var11 != 0);
      long var12 = 0L;
      this.Rusherhack$33 = var12;
      long var14 = 0L;
      this.member_028D = var14;
      long var16 = 0L;
      this.member_047F = var16;
      double var18 = 0.0;
      this.reloadCommand = var18;
   }

   public Animation setLoop(boolean var1) {
      boolean var9 = var1;
      Animation var10 = this;
      boolean var8 = var9;
      var10.gatherChunkSourceStats = var8;
      return var10;
   }

   public Animation(Easing var1, long var2) {
      Easing var26 = var1;
      Animation var27 = this;
      C_03BB();
      int var10014 = 3 >> 2;
      int var10016 = 3 ^ 3;
      int var10018 = 3 ^ 3;
      super();
      Easing var11 = Easing.LINEAR;
      var27.field_050E = var11;
      boolean var10020 = true;
      int var12 = var10018;
      var27.member_03EA = (var12 != 0);
      boolean var29 = true;
      int var13 = var10016;
      var27.C_043C = (var13 != 0);
      boolean var28 = true;
      int var14 = var10014;
      var27.gatherChunkSourceStats = (var14 != 0);
      long var15 = 0L;
      var27.Rusherhack$33 = var15;
      long var17 = 0L;
      var27.member_028D = var17;
      long var19 = 0L;
      var27.member_047F = var19;
      double var21 = 0.0;
      var27.reloadCommand = var21;
      Easing var23 = var26;
      var27.field_050E = var23;
      long var24 = var2 * 1000000L;
      var27.Rusherhack$33 = var24;
   }

   public Animation setTween(Easing var1) {
      Easing var9 = var1;
      Animation var10 = this;
      Easing var8 = var9;
      var10.field_050E = var8;
      return var10;
   }

   public Animation reverse() {
      String[] var3 = C_03BB();
      int var10001;
      if (!this.C_043C) {
         var10001 = 4 ^ 5;
         int var10003 = 4 ^ 5;
      } else {
         var10001 = 0;
         boolean var9 = true;
      }

      int var8 = var10001;
      this.C_043C = (var8 != 0);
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

   public static void EventImpl7(String[] var0) {
      Module_8EDE0D = var0;
   }

   public static String[] C_03BB() {
      return Module_8EDE0D;
   }

   static {
      String[] var10000 = new String[3];
      EventImpl7(var10000);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
