package org.rusherhack.client.impl.render;

import java.io.PrintStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11659;
import net.minecraft.class_11785;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_12247;
import net.minecraft.class_12250;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_918;
import net.minecraft.class_10017.class_10018;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_11659.class_11947;
import net.minecraft.class_11683.class_11792;
import net.minecraft.class_12247.class_12248;
import net.minecraft.class_12247.class_12338;
import net.minecraft.class_327.class_6415;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.api.accessors.render.IMixinRenderType;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class RenderImpl6 implements class_11659 {
   private final boolean TextHudElementImpl6;
   private static final class_1921 z;
   private final int Module_CC6D98;
   private final Map<class_1921, class_1921> Ɏ;
   public final boolean Љ;
   private final class_11659 EventImpl10;

   static {
      ItemUtils.$("\u0000C\u0001^\u0017D\u001aW\u0011]-U\u001aW\u001fE-S\u001cB\u001bB\u000bi\u0015Z\u001bX\u0006");
      class_12247.method_75927(PipelineManager.ColorSetting$7);
      String var10002 = DispatchException.$("\u0015\u000b+\u001a*\u000f4Z");
      class_2960 var15 = class_918.field_43087;
      class_12248.method_75934(var10002, var15);
      class_12248 var10003 = class_12248.method_75933(class_12250.field_64070);
      class_12247 var16 = class_12248.method_75938();
      z = class_1921.method_75940((String)var10003, var16);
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
      int var30 = var11;
      RenderImpl6 var31 = this;
      RenderImpl6 var32 = var31;
      if (var14 != null) {
         if (var31.EventImpl10 == null) {
            return;
         }

         var32 = var31;
      }

      int var19 = var30;
      class_11792 var20 = var10;
      int var21 = var9;
      boolean var22 = var8;
      boolean var23 = var7;
      class_1058 var24 = var6;
      int var25 = var5;
      int var26 = var4;
      class_1921 var27 = var3;
      class_4587 var28 = var2;
      class_630 var29 = var1;
      C_01F9(var32.EventImpl10, var29, var28, var27, var26, var25, var24, var23, var22, var21, var20, var19);
   }

   @Override
   public void method_73481(class_4587 var1, class_2680 var2, int var3, int var4, int var5) {
      String var8 = Render$21.EventCancellableImpl2();
      int var17 = var5;
      RenderImpl6 var18 = this;
      if (var8 == null || var18.EventImpl10 != null) {
         int var13 = var17;
         int var14 = var4;
         int var15 = var3;
         class_2680 var16 = var2;
         class_11659.method_73481(var1, var16, var15, var14, var13);
      }
   }

   public <S> void Module_228DA0(
      class_11785 var1,
      class_3879<? super S> var2,
      S var3,
      class_4587 var4,
      class_1921 var5,
      int var6,
      int var7,
      int var8,
      @Nullable class_1058 var9,
      int var10,
      @Nullable class_11792 var11
   ) {
      String var14 = Render$21.EventCancellableImpl2();
      int var46 = var7;
      RenderImpl6 var47 = this;
      class_11785 var48 = var47.Љ;
      if (var14 != null) {
         if (var47.Љ) {
            class_1921 var49 = Ƹ(var5);
            int var52 = 5 >> 3;
            boolean var10012 = true;
            Object var19 = null;
            int var20 = var52;
            class_1058 var21 = var9;
            int var22 = var47.Module_CC6D98;
            int var23 = var46;
            int var24 = var6;
            class_1921 var25 = var49;
            RenderImpl6 var26 = var47;
            class_4587 var27 = var4;
            class_11785.method_73490(
               (class_3879<? super class_4587>)var3, var27, (class_4587)var26, var25, var24, var23, var22, var21, var20, (class_11792)var19
            );
            return;
         }

         var48 = var1;
         class_1921 var10005 = Đ(var5);
         class_11792 var28 = var11;
         int var29 = var10;
         class_1058 var30 = var9;
         int var31 = var8;
         int var32 = var46;
         int var33 = var6;
         class_1921 var34 = var10005;
         RenderImpl6 var35 = var47;
         class_4587 var36 = var4;
         class_11785.method_73490((class_3879<? super class_4587>)var3, var36, (class_4587)var35, var34, var33, var32, var31, var30, var29, var28);
      }

      label41: {
         if (var14 != null) {
            if (var48 == false) {
               return;
            }

            var48 = var47;
            if (var14 == null) {
               break label41;
            }

            RusherhackImpl56(var5);
         }

         if (var48 != false) {
            return;
         }
      }

      boolean var10009 = true;
      int var10008 = 5 >> 3;
      boolean var10010 = true;
      Object var37;
      Object var50 = var37 = null;
      int var38 = var10008;
      Object var39 = var50;
      int var40 = -1;
      int var41 = var46;
      int var42 = var6;
      class_1921 var43 = z;
      class_4587 var44 = var4;
      Object var45 = var3;
      class_11785.method_73490(var2, var45, var44, var43, var42, var41, var40, (class_1058)var39, var38, (class_11792)var37);
   }

   @Override
   public void method_73484(class_4587 var1, class_1921 var2, class_1087 var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      String var12 = Render$21.EventCancellableImpl2();
      int var25 = var9;
      RenderImpl6 var26 = this;
      if (var12 == null || var26.EventImpl10 != null) {
         int var17 = var25;
         int var18 = var8;
         int var19 = var7;
         float var20 = var6;
         float var21 = var5;
         float var22 = var4;
         class_1087 var23 = var3;
         class_1921 var24 = var2;
         class_11659.method_73484(var1, var24, var23, var22, var21, var20, var19, var18, var17);
      }
   }

   @Override
   public void method_73485(class_4587 var1, class_11791 var2) {
      String var5 = Render$21.EventCancellableImpl2();
      class_11791 var11 = var2;
      RenderImpl6 var12 = this;
      if (var5 == null || var12.EventImpl10 != null) {
         class_11791 var10 = var11;
         class_11659.method_73485(var1, var10);
      }
   }

   @Override
   public void method_74315(class_11947 var1) {
      String var4 = Render$21.EventCancellableImpl2();
      class_11947 var5 = var1;
      RenderImpl6 var6 = this;
      if (var4 == null || var6.EventImpl10 != null) {
         class_11659.method_74315(var5);
      }
   }

   @Override
   public class_11785 method_73529(int var1) {
      int var2 = var1;
      RenderImpl6 var3 = this;
      Render$8 var10001 = new Render$8();
      this(var3.EventImpl10, class_11659.method_73529(var2));
      return var10001;
   }

   @Override
   public void method_73488(class_4587 var1, class_10017 var2, Quaternionf var3) {
      String var6 = Render$21.EventCancellableImpl2();
      Quaternionf var13 = var3;
      RenderImpl6 var14 = this;
      if (var6 == null || var14.EventImpl10 != null) {
         Quaternionf var11 = var13;
         class_10017 var12 = var2;
         class_11659.method_73488(var1, var12, var11);
      }
   }

   @Override
   public void method_73483(class_4587 var1, class_1921 var2, class_11660 var3) {
      String var6 = Render$21.EventCancellableImpl2();
      class_11660 var13 = var3;
      RenderImpl6 var14 = this;
      if (var6 == null || var14.EventImpl10 != null) {
         Object var10002;
         Object var10003;
         class_11660 var10004;
         label24: {
            var10002 = var14;
            if (var6 != null) {
               if (!var14.Љ) {
                  var10002 = var2;
                  var10003 = var13;
                  break label24;
               }

               var10002 = var14;
            }

            var10003 = Ƹ(var2);
            var10004 = var13;
         }

         class_11660 var11 = var10004;
         Object var12 = var10003;
         class_11659.method_73483((class_4587)var10002, (class_1921)var12, var11);
      }
   }

   public void Ҵ(
      class_11785 var1, class_4587 var2, class_811 var3, int var4, int var5, int var6, int[] var7, List<class_777> var8, class_1921 var9, class_10445 var10
   ) {
      String var13 = Render$21.EventCancellableImpl2();
      class_1921 var42 = var9;
      RenderImpl6 var43 = this;
      if (var13 != null && var43.Љ) {
         int var10005 = 2 & 5;
         boolean var44 = true;
         int[] var45 = Z(var7);
         class_1921 var10010 = Ƹ(var42);
         class_10445 var18 = class_10445.field_55341;
         class_1921 var19 = var10010;
         RenderImpl6 var20 = var43;
         List var21 = var8;
         int[] var22 = var45;
         RenderImpl6 var23 = var43;
         int var24 = var10005;
         Object var25 = var5;
         class_11785.method_73480((class_4587)var4, (class_811)var25, var24, (int)var23, (int)var22, (int[])var21, (List<class_777>)var20, var19, var18);
      } else {
         label47: {
            String var10003;
            label48: {
               class_1921 var10009 = Đ(var42);
               class_10445 var26 = class_10445.field_55341;
               class_1921 var27 = var10009;
               RenderImpl6 var28 = var43;
               List var29 = var8;
               int[] var30 = var7;
               int var31 = var6;
               Object var32 = var5;
               Object var33 = var4;
               class_11785.method_73480((class_4587)var3, (class_811)var33, (int)var32, var31, (int)var30, (int[])var29, (List<class_777>)var28, var27, var26);
               if (var10 == class_10445.field_55341) {
                  var10003 = var13;
                  if (var13 == null) {
                     break label48;
                  }

                  if (!var43.TextHudElementImpl6) {
                     return;
                  }
               }

               if (var13 == null) {
                  break label47;
               }

               var10003 = RusherhackImpl56(var42);
            }

            if (var10003 != false) {
               return;
            }
         }

         int var10007 = 3 & 4;
         boolean var46 = true;
         class_10445 var34 = class_10445.field_55341;
         class_1921 var35 = z;
         List var36 = var8;
         int[] var37 = var7;
         int var38 = var10007;
         Object var39 = var5;
         Object var40 = var4;
         class_811 var41 = var3;
         class_11785.method_73480(var2, var41, (int)var40, (int)var39, var38, var37, var36, var35, var34);
      }
   }

   private int[] Z(int[] var1) {
      int[] var6 = var1;
      RenderImpl6 var8 = this;
      Render$21.EventCancellableImpl2();
      int[] var7 = (int[])var6.clone();
      int var9 = 3 ^ 3;
      boolean var10002 = true;

      for (int var5 = var9; var9 < var7.length; var9 = var5) {
         var7[var5++] = var8.Module_CC6D98;
      }

      return var7;
   }

   @Override
   public void method_73482(class_4587 var1, @Nullable class_243 var2, int var3, class_2561 var4, boolean var5, int var6, double var7, class_12075 var9) {
      String var12 = Render$21.EventCancellableImpl2();
      RenderImpl6 var13 = this;
      if (var13.EventImpl10 != null) {
         int var10005 = 5 >> 2;
         CallbackInfo var38 = new CallbackInfo("", (5 >> 2 != 0));
         class_1297 var10000 = MixinHelper.getCurrentRenderEntity();
         boolean var10008 = true;
         int var18 = -1;
         CallbackInfo var19 = var38;
         int var20 = var6;
         class_11659 var21 = var13.EventImpl10;
         class_4587 var22 = var1;
         class_2561 var23 = var4;
         var4 = MixinHelper.onRenderEntityNametag(var10000, var23, var22, var21, var20, var19, var18);
         if (var12 != null) {
            if (CallbackInfo.isCancelled()) {
               return;
            }

            class_12075 var24 = var9;
            double var26 = var7;
            int var27 = var6;
            boolean var28 = var5;
            class_2561 var29 = var4;
            int var30 = var3;
            class_243 var31 = var2;
            class_11659.method_73482(var1, var31, var30, var29, var28, var27, var26, var24);
         }

         var10000 = MixinHelper.getCurrentRenderEntity();
         int var32 = 5 >> 2;
         CallbackInfo var33 = var38;
         int var34 = var6;
         class_11659 var35 = var13.EventImpl10;
         class_4587 var36 = var1;
         class_2561 var37 = var4;
         MixinHelper.onRenderEntityNametag(var10000, var37, var36, var35, var34, var33, var32);
      }
   }

   public class_1921 Ƹ(class_1921 var1) {
      class_1921 var2 = var1;
      return Đ(var2);
   }

   private boolean RusherhackImpl56(class_1921 var1) {
      class_1921.toString();
      String.toLowerCase(Locale.ROOT);
      return String.contains(DispatchException.$("\r*\u0003(\u001e"));
   }

   public void C_01F9(
      class_11785 var1,
      class_630 var2,
      class_4587 var3,
      class_1921 var4,
      int var5,
      int var6,
      @Nullable class_1058 var7,
      boolean var8,
      boolean var9,
      int var10,
      @Nullable class_11792 var11,
      int var12
   ) {
      String var15 = Render$21.EventCancellableImpl2();
      boolean var50 = var8;
      RenderImpl6 var51 = this;
      class_11785 var52 = var51.Љ;
      if (var15 != null) {
         if (var51.Љ) {
            class_1921 var53 = Ƹ(var4);
            boolean var10010 = true;
            int var10012 = 3 & 4;
            boolean var10014 = true;
            int var20 = var10012;
            Object var21 = null;
            int var22 = var51.Module_CC6D98;
            int var23 = var10012;
            boolean var24 = var50;
            class_1058 var25 = var7;
            int var26 = var6;
            int var27 = var5;
            class_1921 var28 = var53;
            RenderImpl6 var29 = var51;
            class_11785.method_73494((class_630)var3, (class_4587)var29, var28, var27, var26, var25, var24, (var23 != 0), var22, (class_11792)var21, var20);
            return;
         }

         var52 = var1;
         class_1921 var10004 = Đ(var4);
         int var10009 = 3 & 4;
         boolean var10011 = true;
         int var30 = var12;
         class_11792 var31 = var11;
         int var32 = var10;
         int var33 = var10009;
         boolean var34 = var50;
         class_1058 var35 = var7;
         int var36 = var6;
         int var37 = var5;
         class_1921 var38 = var10004;
         RenderImpl6 var39 = var51;
         class_11785.method_73494((class_630)var3, (class_4587)var39, var38, var37, var36, var35, var34, (var33 != 0), var32, var31, var30);
      }

      label51: {
         label45:
         if (var15 != null) {
            if (var52 == false) {
               var52 = var51.TextHudElementImpl6;
               if (var15 == null) {
                  break label45;
               }

               if (!var51.TextHudElementImpl6) {
                  return;
               }
            }

            var52 = var51;
            if (var15 == null) {
               break label51;
            }

            RusherhackImpl56(var4);
         }

         if (var52 != false) {
            return;
         }
      }

      boolean var10008 = true;
      boolean var54 = true;
      int var55 = 5 >> 3;
      boolean var10013 = true;
      int var40 = var55;
      Object var41 = null;
      int var42 = -1;
      int var43 = var55;
      boolean var44 = var50;
      Object var45 = null;
      int var46 = var6;
      int var47 = var5;
      class_1921 var48 = z;
      class_4587 var49 = var3;
      class_11785.method_73494(var2, var49, var48, var47, var46, (class_1058)var45, var44, (var43 != 0), var42, (class_11792)var41, var40);
   }

   public RenderImpl6(class_11659 var1, boolean var2, int var3, boolean var4) {
      boolean var5 = var4;
      RenderImpl6 var6 = this;
      super();
      var6.Ɏ = new HashMap<>();
      var6.EventImpl10 = var1;
      var6.Љ = var2;
      var6.Module_CC6D98 = var3;
      var6.TextHudElementImpl6 = var5;
   }

   @Override
   public void method_73479(class_4587 var1, float var2, List<class_11680> var3) {
      String var6 = Render$21.EventCancellableImpl2();
      List var13 = var3;
      RenderImpl6 var14 = this;
      if (var6 == null || var14.EventImpl10 != null) {
         List var11 = var13;
         float var12 = var2;
         class_11659.method_73479(var1, var12, var11);
      }
   }

   private class_1921 Đ(class_1921 var1) {
      class_1921 var5 = var1;
      class_12247 var4 = IMixinRenderType.getRenderSetup();
      PrintStream.println("Original RenderType: " + var5);
      PrintStream.println("Textures: " + var4.field_63987);
      return Map.computeIfAbsent(var5, var0 -> {
         Map.values();
         Collection.stream();
         Stream.findFirst();
         Optional.map(class_12338::comp_5228);
         Optional.map(var0x -> {
            ItemUtils.$("D\u0007E\u001aS\u0000^\u0013U\u0019i\u0011^\u0013[\u0001i\u0017X\u0006_\u0006O-P\u001bZ\u001e");
            class_12247.method_75927(PipelineManager.TextHudElementImpl7);
            String var10002 = DispatchException.$("\u0015\u000b+\u001a*\u000f4Z");
            class_2960 var7 = var0x;
            class_12248.method_75934(var10002, var7);
            class_12248.method_75928();
            class_12248.method_75935();
            class_12248 var10005 = class_12248.method_75937();
            class_12247 var8 = class_12248.method_75938();
            return class_1921.method_75940((String)var10005, var8);
         });
         return (class_1921)Optional.orElse(var0);
      });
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
      class_11792 var28 = var10;
      RenderImpl6 var29 = this;
      RenderImpl6 var30 = var29;
      if (var13 != null) {
         if (var29.EventImpl10 == null) {
            return;
         }

         var30 = var29;
      }

      class_11792 var18 = var28;
      int var19 = var9;
      class_1058 var20 = var8;
      int var21 = var7;
      int var22 = var6;
      int var23 = var5;
      class_1921 var24 = var4;
      class_4587 var25 = var3;
      Object var26 = var2;
      class_3879 var27 = var1;
      Module_228DA0(var30.EventImpl10, var27, var26, var25, var24, var23, var22, var21, var20, var19, var18);
   }

   @Override
   public void method_73486(class_4587 var1, class_10018 var2) {
      String var5 = Render$21.EventCancellableImpl2();
      class_10018 var11 = var2;
      RenderImpl6 var12 = this;
      if (var5 == null || var12.EventImpl10 != null) {
         class_10018 var10 = var11;
         class_11659.method_73486(var1, var10);
      }
   }

   @Override
   public void method_73478(class_4587 var1, float var2, float var3, class_5481 var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      String var13 = Render$21.EventCancellableImpl2();
      int var27 = var10;
      RenderImpl6 var28 = this;
      if (var13 == null || var28.EventImpl10 != null) {
         int var18 = var27;
         int var19 = var9;
         int var20 = var8;
         int var21 = var7;
         class_6415 var22 = var6;
         boolean var23 = var5;
         class_5481 var24 = var4;
         float var25 = var3;
         float var26 = var2;
         class_11659.method_73478(var1, var26, var25, var24, var23, var22, var21, var20, var19, var18);
      }
   }

   @Override
   public void method_73480(class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9) {
      String var12 = Render$21.EventCancellableImpl2();
      class_10445 var26 = var9;
      RenderImpl6 var27 = this;
      RenderImpl6 var28 = var27;
      if (var12 != null) {
         if (var27.EventImpl10 == null) {
            return;
         }

         var28 = var27;
      }

      class_10445 var17 = var26;
      class_1921 var18 = var8;
      List var19 = var7;
      int[] var20 = var6;
      int var21 = var5;
      int var22 = var4;
      int var23 = var3;
      class_811 var24 = var2;
      class_4587 var25 = var1;
      Ҵ(var28.EventImpl10, var25, var24, var23, var22, var21, var20, var19, var18, var17);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
