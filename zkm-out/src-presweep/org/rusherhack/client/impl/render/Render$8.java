package org.rusherhack.client.impl.render;

import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11785;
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

public final class Render$8 implements class_11785 {
   private final class_11785 ModuleCommand$6;

   @Override
   public void method_73484(class_4587 var1, class_1921 var2, class_1087 var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      int var24 = var9;
      int var16 = var24;
      int var17 = var8;
      int var18 = var7;
      float var19 = var6;
      float var20 = var5;
      float var21 = var4;
      class_1087 var22 = var3;
      class_1921 var23 = var2;
      class_11785.method_73484(var1, var23, var22, var21, var20, var19, var18, var17, var16);
   }

   @Override
   public void method_73486(class_4587 var1, class_10018 var2) {
      class_10018 var10 = var2;
      class_10018 var9 = var10;
      class_11785.method_73486(var1, var9);
   }

   @Override
   public void method_73481(class_4587 var1, class_2680 var2, int var3, int var4, int var5) {
      int var16 = var5;
      int var12 = var16;
      int var13 = var4;
      int var14 = var3;
      class_2680 var15 = var2;
      class_11785.method_73481(var1, var15, var14, var13, var12);
   }

   @Override
   public void method_73488(class_4587 var1, class_10017 var2, Quaternionf var3) {
      Quaternionf var12 = var3;
      Quaternionf var10 = var12;
      class_10017 var11 = var2;
      class_11785.method_73488(var1, var11, var10);
   }

   @Override
   public void method_74315(class_11947 var1) {
      class_11947 var2 = var1;
      class_11785.method_74315(var2);
   }

   @Override
   public void method_73483(class_4587 var1, class_1921 var2, class_11660 var3) {
      Object var10002;
      Object var10003;
      class_11660 var10004;
      label17: {
         String var6 = Render$21.EventCancellableImpl2();
         class_11660 var13 = var3;
         Render$8 var14 = this;
         var10002 = var14.DataOutputImpl;
         if (var6 != null) {
            if (!var14.DataOutputImpl.Љ) {
               var10002 = var2;
               var10003 = var13;
               break label17;
            }

            var10002 = var14.DataOutputImpl;
         }

         var10003 = RenderImpl6.Ƹ(var2);
         var10004 = var13;
      }

      class_11660 var11 = var10004;
      Object var12 = var10003;
      class_11785.method_73483((class_4587)var10002, (class_1921)var12, var11);
   }

   @Override
   public void method_73482(class_4587 var1, @Nullable class_243 var2, int var3, class_2561 var4, boolean var5, int var6, double var7, class_12075 var9) {
      class_12075 var24 = var9;
      class_12075 var16 = var24;
      double var18 = var7;
      int var19 = var6;
      boolean var20 = var5;
      class_2561 var21 = var4;
      int var22 = var3;
      class_243 var23 = var2;
      class_11785.method_73482(var1, var23, var22, var21, var20, var19, var18, var16);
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
      class_11792 var27 = var10;
      Render$8 var28 = this;
      class_11792 var17 = var27;
      int var18 = var9;
      class_1058 var19 = var8;
      int var20 = var7;
      int var21 = var6;
      int var22 = var5;
      class_1921 var23 = var4;
      class_4587 var24 = var3;
      Object var25 = var2;
      class_3879 var26 = var1;
      RenderImpl6.Module_228DA0(var28.ModuleCommand$6, var26, var25, var24, var23, var22, var21, var20, var19, var18, var17);
   }

   @Override
   public void method_73478(class_4587 var1, float var2, float var3, class_5481 var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      int var26 = var10;
      int var17 = var26;
      int var18 = var9;
      int var19 = var8;
      int var20 = var7;
      class_6415 var21 = var6;
      boolean var22 = var5;
      class_5481 var23 = var4;
      float var24 = var3;
      float var25 = var2;
      class_11785.method_73478(var1, var25, var24, var23, var22, var21, var20, var19, var18, var17);
   }

   @Override
   public void method_73479(class_4587 var1, float var2, List<class_11680> var3) {
      List var12 = var3;
      List var10 = var12;
      float var11 = var2;
      class_11785.method_73479(var1, var11, var10);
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
      int var29 = var11;
      Render$8 var30 = this;
      int var18 = var29;
      class_11792 var19 = var10;
      int var20 = var9;
      boolean var21 = var8;
      boolean var22 = var7;
      class_1058 var23 = var6;
      int var24 = var5;
      int var25 = var4;
      class_1921 var26 = var3;
      class_4587 var27 = var2;
      class_630 var28 = var1;
      RenderImpl6.C_01F9(var30.ModuleCommand$6, var28, var27, var26, var25, var24, var23, var22, var21, var20, var19, var18);
   }

   @Override
   public void method_73480(class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9) {
      class_10445 var25 = var9;
      Render$8 var26 = this;
      class_10445 var16 = var25;
      class_1921 var17 = var8;
      List var18 = var7;
      int[] var19 = var6;
      int var20 = var5;
      int var21 = var4;
      int var22 = var3;
      class_811 var23 = var2;
      class_4587 var24 = var1;
      RenderImpl6.Ҵ(var26.ModuleCommand$6, var24, var23, var22, var21, var20, var19, var18, var17, var16);
   }

   public Render$8(RenderImpl6 var1, class_11785 var2) {
      class_11785 var3 = var2;
      var2 = this;
      var2.DataOutputImpl = var1;
      super();
      var2.ModuleCommand$6 = var3;
   }

   @Override
   public void method_73485(class_4587 var1, class_11791 var2) {
      class_11791 var10 = var2;
      class_11791 var9 = var10;
      class_11785.method_73485(var1, var9);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
