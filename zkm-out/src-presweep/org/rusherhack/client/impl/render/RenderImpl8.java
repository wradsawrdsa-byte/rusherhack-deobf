package org.rusherhack.client.impl.render;

import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11661;
import net.minecraft.class_11785;
import net.minecraft.class_11788;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_10017.class_10018;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_11659.class_11947;
import net.minecraft.class_11683.class_11792;
import net.minecraft.class_327.class_6415;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

public final class RenderImpl8 extends class_11661 {
   public int ScaledElementBaseImpl;
   private final class_11661 Ȟ;

   @Override
   public void method_73483(class_4587 var1, class_1921 var2, class_11660 var3) {
      String var6 = Render$21.EventCancellableImpl2();
      class_11660 var15 = var3;
      RenderImpl8 var16 = this;
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      class_11788 var10001 = var16.method_73531(var10002);
      class_11660 var11 = var15;
      class_1921 var12 = var2;
      class_11788.method_73483(var1, var12, var11);
      if (var6 == null || ((RenderImpl8)var10001).Ȟ != null) {
         class_11660 var13 = var15;
         class_1921 var14 = var2;
         class_11661.method_73483(var1, var14, var13);
      }
   }

   @Override
   public void method_73481(class_4587 var1, class_2680 var2, int var3, int var4, int var5) {
      String var8 = Render$21.EventCancellableImpl2();
      int var21 = var4;
      RenderImpl8 var22 = this;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      class_11788 var10001 = var22.method_73531(var10002);
      int var13 = var22.ScaledElementBaseImpl;
      int var14 = var21;
      int var15 = var3;
      class_2680 var16 = var2;
      class_11788.method_73481(var1, var16, var15, var14, var13);
      if (var8 == null || ((RenderImpl8)var10001).Ȟ != null) {
         int var17 = var5;
         int var18 = var21;
         int var19 = var3;
         class_2680 var20 = var2;
         class_11661.method_73481(var1, var20, var19, var18, var17);
      }
   }

   @Override
   public void method_73480(class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9) {
      String var12 = Render$21.EventCancellableImpl2();
      class_10445 var33 = var9;
      RenderImpl8 var34 = this;
      int var10002 = 3 >> 2;
      boolean var10004 = true;
      class_11788 var10001 = var34.method_73531(var10002);
      class_10445 var17 = var33;
      class_1921 var18 = var8;
      List var19 = var7;
      int[] var20 = var6;
      int var21 = var34.ScaledElementBaseImpl;
      int var22 = var4;
      int var23 = var3;
      class_811 var24 = var2;
      class_11788.method_73480(var1, var24, var23, var22, var21, var20, var19, var18, var17);
      if (var12 == null || ((RenderImpl8)var10001).Ȟ != null) {
         class_10445 var25 = var33;
         class_1921 var26 = var8;
         List var27 = var7;
         int[] var28 = var6;
         int var29 = var5;
         int var30 = var4;
         int var31 = var3;
         class_811 var32 = var2;
         class_11661.method_73480(var1, var32, var31, var30, var29, var28, var27, var26, var25);
      }
   }

   @Override
   public class_11788 method_73531(int var1) {
      int var2 = var1;
      RenderImpl8 var3 = this;
      Render$7 var10001 = new Render$7();
      class_11788 var10003 = var3.method_73531(var2);
      class_11661 var10004;
      class_11788 var10005;
      if (var3.Ȟ != null) {
         var10004 = var3.Ȟ;
         var10005 = class_11661.method_73531(var2);
      } else {
         var10004 = null;
      }

      this(var10003, var10004, var10005);
      return var10001;
   }

   @Override
   public void method_73494(
      class_630 var1,
      class_4587 var2,
      class_1921 var3,
      int var4,
      int var5,
      @Nullable class_1058 var6,
      boolean var7,
      boolean var8,
      int var9,
      @Nullable class_11792 var10,
      int var11
   ) {
      String var14 = Render$21.EventCancellableImpl2();
      int var39 = var9;
      RenderImpl8 var40 = this;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      class_11788 var10001 = var40.method_73531(var10002);
      int var19 = var40.ScaledElementBaseImpl;
      Object var20 = null;
      int var21 = var39;
      boolean var22 = var8;
      boolean var23 = var7;
      class_1058 var24 = var6;
      int var25 = var5;
      int var26 = var4;
      class_1921 var27 = var3;
      class_4587 var28 = var2;
      class_11788.method_73494(var1, var28, var27, var26, var25, var24, var23, var22, var21, (class_11792)var20, var19);
      if (var14 == null || ((RenderImpl8)var10001).Ȟ != null) {
         int var29 = var11;
         class_11792 var30 = var10;
         int var31 = var39;
         boolean var32 = var8;
         boolean var33 = var7;
         class_1058 var34 = var6;
         int var35 = var5;
         int var36 = var4;
         class_1921 var37 = var3;
         class_4587 var38 = var2;
         class_11661.method_73494(var1, var38, var37, var36, var35, var34, var33, var32, var31, var30, var29);
      }
   }

   public void Ӕ(int var1) {
      int var9 = var1;
      RenderImpl8 var10 = this;
      int var8 = var9;
      var10.ScaledElementBaseImpl = var8;
   }

   @Override
   public class_11785 method_73529(int var1) {
      int var2 = var1;
      return method_73531(var2);
   }

   @Override
   public void method_73488(class_4587 var1, class_10017 var2, Quaternionf var3) {
      String var6 = Render$21.EventCancellableImpl2();
      Quaternionf var13 = var3;
      RenderImpl8 var14 = this;
      if (var6 == null || var14.Ȟ != null) {
         Quaternionf var11 = var13;
         class_10017 var12 = var2;
         class_11661.method_73488(var1, var12, var11);
      }
   }

   @Override
   public void method_74315(class_11947 var1) {
      String var4 = Render$21.EventCancellableImpl2();
      class_11947 var5 = var1;
      RenderImpl8 var6 = this;
      if (var4 == null || var6.Ȟ != null) {
         class_11661.method_74315(var5);
      }
   }

   @Override
   public void method_73478(class_4587 var1, float var2, float var3, class_5481 var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      String var13 = Render$21.EventCancellableImpl2();
      int var27 = var10;
      RenderImpl8 var28 = this;
      if (var13 == null || var28.Ȟ != null) {
         int var18 = var27;
         int var19 = var9;
         int var20 = var8;
         int var21 = var7;
         class_6415 var22 = var6;
         boolean var23 = var5;
         class_5481 var24 = var4;
         float var25 = var3;
         float var26 = var2;
         class_11661.method_73478(var1, var26, var25, var24, var23, var22, var21, var20, var19, var18);
      }
   }

   @Override
   public void method_73482(class_4587 var1, @Nullable class_243 var2, int var3, class_2561 var4, boolean var5, int var6, double var7, class_12075 var9) {
      String var12 = Render$21.EventCancellableImpl2();
      class_12075 var25 = var9;
      RenderImpl8 var26 = this;
      if (var12 == null || var26.Ȟ != null) {
         class_12075 var17 = var25;
         double var19 = var7;
         int var20 = var6;
         boolean var21 = var5;
         class_2561 var22 = var4;
         int var23 = var3;
         class_243 var24 = var2;
         class_11661.method_73482(var1, var24, var23, var22, var21, var20, var19, var17);
      }
   }

   @Override
   public void method_72953() {
      String var3 = Render$21.EventCancellableImpl2();
      RenderImpl8 var10000 = this;
      if (var3 != null) {
         if (this.Ȟ != null) {
            class_11661.method_72953();
         }

         var10000 = this;
      }

      var10000.method_72953();
   }

   @Override
   public <S> void method_73490(
      class_3879<? super S> var1,
      S var2,
      class_4587 var3,
      class_1921 var4,
      int var5,
      int var6,
      int var7,
      @Nullable class_1058 var8,
      int var9,
      @Nullable class_11792 var10
   ) {
      String var13 = Render$21.EventCancellableImpl2();
      class_1058 var36 = var8;
      RenderImpl8 var37 = this;
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      class_11788 var10001 = var37.method_73531(var10002);
      Object var18 = null;
      int var19 = var37.ScaledElementBaseImpl;
      class_1058 var20 = var36;
      int var21 = var7;
      int var22 = var6;
      int var23 = var5;
      class_1921 var24 = var4;
      class_4587 var25 = var3;
      Object var26 = var2;
      class_11788.method_73490(var1, var26, var25, var24, var23, var22, var21, var20, var19, (class_11792)var18);
      if (var13 == null || ((RenderImpl8)var10001).Ȟ != null) {
         class_11792 var27 = var10;
         int var28 = var9;
         class_1058 var29 = var36;
         int var30 = var7;
         int var31 = var6;
         int var32 = var5;
         class_1921 var33 = var4;
         class_4587 var34 = var3;
         Object var35 = var2;
         class_11661.method_73490(var1, var35, var34, var33, var32, var31, var30, var29, var28, var27);
      }
   }

   @Override
   public void method_73485(class_4587 var1, class_11791 var2) {
      String var5 = Render$21.EventCancellableImpl2();
      class_11791 var12 = var2;
      RenderImpl8 var13 = this;
      int var10002 = 3 & 4;
      boolean var10004 = true;
      class_11788 var10001 = var13.method_73531(var10002);
      class_11791 var10 = var12;
      class_11788.method_73485(var1, var10);
      if (var5 == null || ((RenderImpl8)var10001).Ȟ != null) {
         class_11791 var11 = var12;
         class_11661.method_73485(var1, var11);
      }
   }

   @Override
   public void method_73486(class_4587 var1, class_10018 var2) {
      String var5 = Render$21.EventCancellableImpl2();
      class_10018 var11 = var2;
      RenderImpl8 var12 = this;
      if (var5 == null || var12.Ȟ != null) {
         class_10018 var10 = var11;
         class_11661.method_73486(var1, var10);
      }
   }

   @Override
   public void method_73479(class_4587 var1, float var2, List<class_11680> var3) {
      String var6 = Render$21.EventCancellableImpl2();
      List var13 = var3;
      RenderImpl8 var14 = this;
      if (var6 == null || var14.Ȟ != null) {
         List var11 = var13;
         float var12 = var2;
         class_11661.method_73479(var1, var12, var11);
      }
   }

   @Override
   public void method_73484(class_4587 var1, class_1921 var2, class_1087 var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      String var12 = Render$21.EventCancellableImpl2();
      int var33 = var8;
      RenderImpl8 var34 = this;
      int var10002 = 3 ^ 3;
      boolean var10004 = true;
      class_11788 var10001 = var34.method_73531(var10002);
      int var17 = var34.ScaledElementBaseImpl;
      int var18 = var33;
      int var19 = var7;
      float var20 = var6;
      float var21 = var5;
      float var22 = var4;
      class_1087 var23 = var3;
      class_1921 var24 = var2;
      class_11788.method_73484(var1, var24, var23, var22, var21, var20, var19, var18, var17);
      if (var12 == null || ((RenderImpl8)var10001).Ȟ != null) {
         int var25 = var9;
         int var26 = var33;
         int var27 = var7;
         float var28 = var6;
         float var29 = var5;
         float var30 = var4;
         class_1087 var31 = var3;
         class_1921 var32 = var2;
         class_11661.method_73484(var1, var32, var31, var30, var29, var28, var27, var26, var25);
      }
   }

   public RenderImpl8(class_11661 var1) {
      class_11661 var9 = var1;
      var1 = this;
      int var10003 = 3 & 4;
      super();
      boolean var10005 = true;
      int var8 = var10003;
      var1.ScaledElementBaseImpl = var8;
      var1.Ȟ = var9;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
