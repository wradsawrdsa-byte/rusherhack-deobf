package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1044;
import net.minecraft.class_1060;
import net.minecraft.class_11228;
import net.minecraft.class_11231;
import net.minecraft.class_11233;
import net.minecraft.class_11234;
import net.minecraft.class_11235;
import net.minecraft.class_11236;
import net.minecraft.class_11237;
import net.minecraft.class_11238;
import net.minecraft.class_11244;
import net.minecraft.class_11246;
import net.minecraft.class_11661;
import net.minecraft.class_11684;
import net.minecraft.class_11697;
import net.minecraft.class_12137;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4599;
import net.minecraft.class_776;
import net.minecraft.class_8030;
import net.minecraft.class_9848;
import net.minecraft.class_332.class_8214;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.ț;
import org.rusherhack.client.τ;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.setting.Setting;

public final class Ъ implements IRenderer2D {
   private final class_11684 պ;
   private IFontRenderer ч;
   private int ҋ;
   private final class_11228 ǟ;
   public static final Ъ ɚ = new Ъ();
   private boolean ɍ;
   private boolean ȇ;
   private class_332 ǹ;
   private final class_11246 ˢ;
   private final class_11661 ŕ;
   private static final Map e = new HashMap(13);

   @Override
   public void end() {
      String[] var3 = Ο.Ȝ();
      Ъ var5 = this;
      if (var3 == null && !isBuilding()) {
         throw new IllegalStateException(τ.ˤ("{rA=Wh\\qQt[z"));
      }

      class_332 var4 = var5.ǹ;
      class_332 var10000 = 3 ^ 3;
      int var10002 = 1;
      class_332 var15 = var10000;

      while (true) {
         if (var10000 < var5.ҋ) {
            var15++;
            var10000 = var4;
            class_332.method_44380();
            if (var3 == null) {
               continue;
            }
            break;
         }

         Ъ var17 = var5;
         if (var3 == null) {
            if (var5.ч != null) {
               IFontRenderer.end();
            }

            var17 = var5;
            Object var10 = null;
            var5.ч = (IFontRenderer)var10;
            var15 = var5.ɍ;
            int var10004 = 3 >> 2;
            boolean var10006 = true;
            int var11 = var10004;
            var5.ȇ = (var11 != 0);
            Object var12 = null;
            var5.ǹ = (class_332)var12;
            var10002 = 5 >> 3;
            boolean var19 = true;
            int var13 = var10002;
            var5.ɍ = (var13 != 0);
         }

         int var10001 = 3 ^ 3;
         boolean var10003 = true;
         int var14 = var10001;
         var17.ҋ = var14;
         var10000 = var15;
         break;
      }

      if (var10000 != false) {
         GpuBufferSlice var16;
         if ((var16 = RenderSystem.getShaderFog()) == null) {
            throw new IllegalStateException(PlayerMessage.$(";)\t%\r3H'\u0007&H#\u001d'\u000e$\u001aa\u00012H/\u00075H \u001e \u0001-\t#\u0004$"));
         }

         class_11228.method_70890(var16);
         class_11228.method_70879();
         class_11661.method_72954();
         class_11684.method_74817();
      }
   }

   @Override
   public void begin(class_332 var1) {
      class_332 var9 = var1;
      ű var8 = ű.ͱ;
      begin(var9, var8);
   }

   @Override
   public void drawEllipse(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      float var23 = var9;
      Ъ var27 = this;
      Matrix3x2f var10001 = new Matrix3x2f;
      var27.ǹ./* $VF: Unable to resugar constructor */<init>(class_332.method_51448());
      Matrix3x2f var14 = var10001;
      float var25 = (float)(var1 - var5);
      float var2 = (float)(var3 - var7);
      float var26 = (float)var5 * 2.0F;
      float var4 = (float)var7 * 2.0F;
      Ȼ var10002 = new Ȼ;
      RenderPipeline var10003 = PipelineManager.ʉ;
      class_11231 var10004 = class_11231.method_70899();
      class_332 var10005 = var27.ǹ;
      class_8030 var10007 = н(var25, var2, var26, var4);
      int var22 = var11;
      int var21 = var10;
      float var20 = var23;
      float var19 = var26;
      float var18 = var4;
      float var17 = var2;
      float var16 = var25;
      Matrix3x2f var15 = var14;
      var10003./* $VF: Unable to resugar constructor */<init>(
         var10004, var10005, var27, var10007, var8 -> lambda$drawEllipse$4(var15, var16, var17, var18, var19, var20, var21, var22, var8)
      );
      Ȼ var24 = var10002;
      IMixinGuiGraphics.getGuiRenderState();
      class_11246.method_70919(var24);
   }

   @Override
   public void drawGradientRectangle(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      int var31 = var13;
      Ъ var34 = this;
      Matrix3x2f var10001 = new Matrix3x2f;
      var34.ǹ./* $VF: Unable to resugar constructor */<init>(class_332.method_51448());
      Matrix3x2f var17 = var10001;
      float var33 = (float)(var5 - var1);
      float var6 = (float)(var7 - var3);
      Ȼ var10002 = new Ȼ;
      RenderPipeline var10003 = PipelineManager.ƥ;
      class_11231 var10004 = class_11231.method_70899();
      class_332 var10005 = var34.ǹ;
      class_8030 var10007 = н(var1, var3, var9, var11);
      double var29 = var9;
      double var27 = var11;
      int var26 = var14;
      int var25 = var31;
      float var24 = var6;
      float var23 = var33;
      double var21 = var3;
      double var19 = var1;
      Matrix3x2f var18 = var17;
      var10003./* $VF: Unable to resugar constructor */<init>(
         var10004, var10005, var34, var10007, var13x -> lambda$drawGradientRectangle$0(var18, var19, var21, var23, var24, var25, var26, var27, var29, var13x)
      );
      Ȼ var32 = var10002;
      IMixinGuiGraphics.getGuiRenderState();
      class_11246.method_70919(var32);
   }

   @Override
   public void drawLine(double var1, double var3, double var5, double var7, float var9, int var10) {
      Ъ var20 = this;
      Ο.Ȝ();
      Matrix3x2f var10001 = new Matrix3x2f;
      var20.ǹ./* $VF: Unable to resugar constructor */<init>(class_332.method_51448());
      Matrix3x2f var14 = var10001;
      Matrix3x2f var13 = var10001;
      float var15 = (float)var1;
      float var16 = (float)var3;
      float var17 = (float)var5;
      float var18 = (float)var7;
      float var19 = var17 - var15;
      float var41 = var18 - var16;
      float var21;
      float var53 = var21 = (float)Math.sqrt(var19 * var19 + var41 * var41);
      float var10002 = 1.0E-5F;
      if (var13 == null) {
         if (var53 < 1.0E-5F) {
            return;
         }

         var53 = var9;
         var10002 = 0.5F;
      }

      float var22 = var53 * var10002;
      float var42 = -var41 / var21 * var22;
      var19 = var19 / var21 * var22;
      var21 = var15 + var42;
      var22 = var16 + var19;
      var15 -= var42;
      var16 -= var19;
      float var23 = var17 + var42;
      float var24 = var18 + var19;
      var17 -= var42;
      var18 -= var19;
      double var25 = Math.ceil(var9) + 2.0;
      double var27 = Math.min(var1, var5) - var25;
      double var29 = Math.min(var3, var7) - var25;
      var1 = Math.abs(var5 - var1) + var25 * 2.0;
      var3 = Math.abs(var7 - var3) + var25 * 2.0;
      Ȼ var54 = new Ȼ;
      RenderPipeline var10003 = PipelineManager.Ì;
      class_11231 var10004 = class_11231.method_70899();
      class_332 var10005 = var20.ǹ;
      class_8030 var10007 = н(var27, var29, var1, var3);
      float var40 = var16;
      float var39 = var15;
      float var38 = var18;
      float var37 = var17;
      float var36 = var24;
      float var35 = var23;
      int var34 = var10;
      float var33 = var22;
      float var32 = var21;
      Matrix3x2f var31 = var14;
      var10003./* $VF: Unable to resugar constructor */<init>(
         var10004, var10005, var20, var10007, var10x -> lambda$drawLine$5(var31, var32, var33, var34, var35, var36, var37, var38, var39, var40, var10x)
      );
      Ȼ var45 = var54;
      IMixinGuiGraphics.getGuiRenderState();
      class_11246.method_70919(var45);
   }

   private void ւ(class_332 var1, Matrix3x2fStack var2, IFontRenderer var3, boolean var4) {
      String[] var7 = Ο.Ȝ();
      class_332 var17 = var1;
      Ъ var18 = this;
      if (var7 == null) {
         if (isBuilding()) {
            throw new IllegalStateException(PlayerMessage.$(")-\u001a$\t%\u0011a\n4\u0001-\f(\u0006&"));
         }

         class_332 var12 = var17;
         var18.ǹ = var12;
         IMixinGuiGraphics.setPose(var2);
         int var10006 = 3 & 4;
         int var13 = 5 >> 2;
         var18.ȇ = (var13 != 0);
         boolean var14 = var4;
         var18.ɍ = var14;
         boolean var10008 = true;
         int var15 = var10006;
         var18.ҋ = var15;
         IFontRenderer var16 = var3;
         var18.ч = var16;
      }

      if (var7 != null || var18.ч != null) {
         IFontRenderer.begin(var17);
      }
   }

   public Ъ() {
      Ъ var3 = this;
      int var10002 = 5 >> 3;
      int var10008 = 3 ^ 3;
      int var10012 = 2 & 5;
      var3./* $VF: Unable to resugar constructor */<init>();
      boolean var10014 = true;
      int var9 = var10012;
      var3.ȇ = (var9 != 0);
      Object var10 = null;
      var3.ǹ = (class_332)var10;
      boolean var10010 = true;
      int var11 = var10008;
      var3.ɍ = (var11 != 0);
      Object var12 = null;
      var3.ч = (IFontRenderer)var12;
      var3.ˢ = new class_11246();
      var3.ŕ = new class_11661();
      boolean var10004 = true;
      int var13 = var10002;
      var3.ҋ = var13;
      class_310.method_22940();
      class_4598 var14 = class_4599.method_23000();
      class_11697 var4 = class_310.method_72703();
      new class_11684;
      class_776 var10009 = class_310.method_1541();
      var4./* $VF: Unable to resugar constructor */<init>(
         Globals.mc,
         class_310.method_22940(),
         class_4599.method_23003(),
         Globals.mc,
         class_310.method_22940(),
         class_4599.method_23001(),
         Globals.mc.field_1772
      );
      var10009.պ = var14;
      class_11228 var15 = new class_11228;
      class_11246 var10011 = var3.ˢ;
      class_11661 var10013 = var3.ŕ;
      class_11684 var16 = var3.պ;
      class_11235 var10015 = new class_11235;
      var14./* $VF: Unable to resugar constructor */<init>(Globals.mc, class_310.method_1561());
      var10011./* $VF: Unable to resugar constructor */<init>(
         var14,
         var10013,
         var16,
         var10015,
         List.of(var10015, new class_11238(var14), new class_11234(var14), new class_11233(var14, var4), new class_11237(var14, var4), new class_11236(var14))
      );
      var15.ǟ = var15;
   }

   @Override
   public void drawRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      float var27 = var9;
      Ъ var29 = this;
      Matrix3x2f var10001 = new Matrix3x2f;
      var29.ǹ./* $VF: Unable to resugar constructor */<init>(class_332.method_51448());
      Matrix3x2f var14 = var10001;
      Ȼ var10002 = new Ȼ;
      RenderPipeline var10003 = PipelineManager.Э;
      class_11231 var10004 = class_11231.method_70899();
      class_332 var10005 = var29.ǹ;
      class_8030 var10007 = н(var1, var3, var5, var7);
      int var26 = var11;
      int var25 = var10;
      float var24 = var27;
      double var22 = var5;
      double var20 = var7;
      double var18 = var3;
      double var16 = var1;
      Matrix3x2f var15 = var14;
      var10003./* $VF: Unable to resugar constructor */<init>(
         var10004, var10005, var29, var10007, var12 -> lambda$drawRectangle$1(var15, var16, var18, var20, var22, var24, var25, var26, var12)
      );
      Ȼ var28 = var10002;
      IMixinGuiGraphics.getGuiRenderState();
      class_11246.method_70919(var28);
   }

   @Override
   public boolean isBuilding() {
      return this.ȇ;
   }

   @Override
   public void popScissorBox() {
      class_332 var10002 = this.ǹ;
      class_332.method_44380();
      int var10006 = 2 ^ 3;
      int var7 = ((Ъ)var10002).ҋ - (2 ^ 3);
      ((Ъ)var10002).ҋ = var7;
      if (this.ҋ < 0) {
         throw new IllegalStateException(τ.ˤ("{r\u0015nVtFnZoWrM=Ar\u0015mZm"));
      }
   }

   @Override
   public void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, float var10, double var11) {
      String[] var15 = Ο.Ȝ();
      Object var16 = this;
      if (var1 != null) {
         double var66;
         int var10000 = (var66 = var6 - 0.0) == 0.0 ? 0 : (var66 < 0.0 ? -1 : 1);
         if (var15 == null) {
            if (var10000 == 0) {
               return;
            }

            double var67;
            var10000 = (var67 = var8 - 0.0) == 0.0 ? 0 : (var67 < 0.0 ? -1 : 1);
         }

         if (var15 == null) {
            if (var10000 == 0) {
               return;
            }

            float var68;
            var10000 = (var68 = var10 - 0.0F) == 0.0F ? 0 : (var68 < 0.0F ? -1 : 1);
         }

         if (var10000 > 0) {
            if ((var15 != null || (this = ԣ.Ը(var1)) != null) && ț.и() != null) {
               class_310.method_1531();
               class_1044 var17 = class_1060.method_4619(ț.и());
               Matrix3x2f var10005 = new Matrix3x2f;
               ((Ъ)var16).ǹ./* $VF: Unable to resugar constructor */<init>(class_332.method_51448());
               Matrix3x2f var18 = var10005;
               float var10009 = IGraphic.getXOffset();
               float var19 = this / ț.Ԁ();
               float var10010 = IGraphic.getYOffset();
               float var20 = this / ț.ӝ();
               IGraphic.getXOffset();
               float var10012 = var1 + IGraphic.getWidth();
               float var21 = this / ț.Ԁ();
               IGraphic.getYOffset();
               float var10014 = var1 + IGraphic.getHeight();
               float var60 = this / ț.ӝ();
               int var61 = class_9848.method_61317(var10);
               if (var11 <= 0.0) {
                  new Ȼ;
                  GpuTextureView var62 = class_1044.method_71659();
                  class_12137 var26 = class_1044.method_75484();
                  class_11231 var63 = class_11231.method_70900((GpuTextureView)var17, var26);
                  class_332 var64 = ((Ъ)var16).ǹ;
                  class_8030 var65 = н(var2, var4, var6, var8);
                  float var41 = var21;
                  double var39 = var6;
                  float var38 = var60;
                  double var36 = var8;
                  int var35 = var61;
                  float var34 = var20;
                  float var33 = var19;
                  double var31 = var4;
                  double var29 = var2;
                  Matrix3x2f var28 = var18;
                  var62./* $VF: Unable to resugar constructor */<init>(
                     var63,
                     var64,
                     (class_332)var16,
                     var65,
                     var14 -> lambda$drawGraphicRectangle$6(var28, var29, var31, var33, var34, var35, var36, var38, var39, var41, var14)
                  );
                  class_1044 var59 = var17;
                  IMixinGuiGraphics.getGuiRenderState();
                  class_11246.method_70919((class_11244)var59);
                  return;
               }

               new Ȼ;
               GpuTextureView var10019 = class_1044.method_71659();
               class_12137 var27 = class_1044.method_75484();
               class_11231 var10020 = class_11231.method_70900((GpuTextureView)var17, var27);
               class_332 var10021 = ((Ъ)var16).ǹ;
               class_8030 var10023 = н(var2, var4, var6, var8);
               float var57 = var21;
               float var56 = var60;
               int var55 = var61;
               double var53 = var11;
               double var51 = var8;
               double var49 = var6;
               float var48 = var20;
               float var47 = var19;
               double var45 = var4;
               double var43 = var2;
               Matrix3x2f var42 = var18;
               var10019./* $VF: Unable to resugar constructor */<init>(
                  var10020,
                  var10021,
                  (class_332)var16,
                  var10023,
                  var16x -> lambda$drawGraphicRectangle$7(var42, var43, var45, var47, var48, var49, var51, var53, var55, var56, var57, var16x)
               );
               class_1044 var58 = var17;
               IMixinGuiGraphics.getGuiRenderState();
               class_11246.method_70919((class_11244)var58);
               return;
            }

            return;
         }
      }
   }

   private class_8030 н(double var1, double var3, double var5, double var7) {
      IMixinGuiGraphics.getScissorStack();
      class_8030 var12 = class_8214.method_70863();
      Ο.Ȝ();
      int var15 = class_3532.method_15357(var1);
      int var14 = class_3532.method_15357(var3);
      int var17 = class_3532.method_15384(var1 + var5);
      int var2 = class_3532.method_15384(var3 + var7);
      new class_8030(var15, var14, var17 - var15, var2 - var14);
      class_8030 var16 = class_8030.method_71523((Matrix3x2fc)class_332.method_51448());
      return var12 != null ? class_8030.method_49701(var16) : var16;
   }

   @Override
   public void begin(class_332 var1, IFontRenderer var2) {
      IFontRenderer var12 = var2;
      Matrix3x2fStack var10003 = class_332.method_51448();
      int var10005 = 2 & 5;
      boolean var10007 = true;
      int var9 = var10005;
      IFontRenderer var10 = var12;
      Matrix3x2fStack var11 = var10003;
      ւ(var1, var11, var10, (var9 != 0));
   }

   @Override
   public void scissorBox(double var1, double var3, double var5, double var7) {
      class_332 var10001 = this.ǹ;
      class_332.method_44379(
         class_3532.method_15357(var1), class_3532.method_15357(var3), class_3532.method_15384(var1 + var5), class_3532.method_15384(var3 + var7)
      );
      int var10005 = 3 & 5;
      int var15 = ((Ъ)var10001).ҋ + (3 & 5);
      ((Ъ)var10001).ҋ = var15;
   }

   @Override
   public void queue(Runnable var1) {
   }

   @Override
   public void drawTriangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      Ъ var23 = this;
      Matrix3x2f var10001 = new Matrix3x2f;
      var23.ǹ./* $VF: Unable to resugar constructor */<init>(class_332.method_51448());
      Matrix3x2f var15 = var10001;
      var7 = Math.toRadians(var7);
      double var21 = var5 / 2.0 * Math.sqrt(3.0) * 2.0 / 3.0;
      float var17 = (float)(var1 + var21 * Math.cos(var7 + (Math.PI / 2)));
      float var18 = (float)(var3 - var21 * Math.sin(var7 + (Math.PI / 2)));
      float var19 = (float)(var1 + var21 * Math.cos(var7 + (Math.PI / 2) + (Math.PI * 2.0 / 3.0)));
      float var20 = (float)(var3 - var21 * Math.sin(var7 + (Math.PI / 2) + (Math.PI * 2.0 / 3.0)));
      float var36 = (float)(var1 + var21 * Math.cos(var7 + (Math.PI / 2) + (Math.PI * 4.0 / 3.0)));
      float var16 = (float)(var3 - var21 * Math.sin(var7 + (Math.PI / 2) + (Math.PI * 4.0 / 3.0)));
      var1 = Math.min(var17, Math.min(var19, var36));
      var3 = Math.min(var18, Math.min(var20, var16));
      var7 = Math.max(var17, Math.max(var19, var36));
      var21 = Math.max(var18, Math.max(var20, var16));
      var7 -= var1;
      var21 -= var3;
      Ȼ var10002 = new Ȼ;
      RenderPipeline var10003 = PipelineManager.Ĺ;
      class_11231 var10004 = class_11231.method_70899();
      class_332 var10005 = var23.ǹ;
      class_8030 var10007 = н(var1, var3, var7, var21);
      float var35 = var16;
      float var34 = var36;
      float var33 = var20;
      float var32 = var19;
      int var31 = var11;
      int var30 = var10;
      float var29 = var9;
      double var27 = var5;
      float var26 = var18;
      float var25 = var17;
      Matrix3x2f var24 = var15;
      var10003./* $VF: Unable to resugar constructor */<init>(
         var10004,
         var10005,
         var23,
         var10007,
         var12 -> lambda$drawTriangle$3(var24, var25, var26, var27, var29, var30, var31, var32, var33, var34, var35, var12)
      );
      Ȼ var42 = var10002;
      Ο.Ȝ();
      class_11246 var45 = IMixinGuiGraphics.getGuiRenderState();
      class_11246.method_70919(var42);
      class_11246 var14 = var45;
      if (var14 != null) {
         Setting.Ǭ(false);
      }
   }

   @Override
   public void begin(Matrix3x2fStack var1, IFontRenderer var2) {
      Ъ var6 = this;
      int var5 = (int)class_312.method_68879(class_310.method_22683());
      int var14 = (int)class_312.method_68883(class_310.method_22683());
      class_332 var10005 = new class_332(Globals.mc, var6.ˢ, var5, var14);
      int var11 = 3 & 5;
      IFontRenderer var12 = var2;
      Matrix3x2fStack var13 = var1;
      ւ(var10005, var13, var12, (var11 != 0));
   }

   @Override
   public void flushQueue() {
   }

   @Override
   public void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13) {
      float var31 = var11;
      Ъ var33 = this;
      Matrix3x2f var10001 = new Matrix3x2f;
      var33.ǹ./* $VF: Unable to resugar constructor */<init>(class_332.method_51448());
      Matrix3x2f var16 = var10001;
      Ȼ var10002 = new Ȼ;
      RenderPipeline var10003 = PipelineManager.Ǫ;
      class_11231 var10004 = class_11231.method_70899();
      class_332 var10005 = var33.ǹ;
      class_8030 var10007 = н(var1, var3, var5, var7);
      int var30 = var13;
      int var29 = var12;
      float var28 = var31;
      double var26 = var9;
      double var24 = var5;
      double var22 = var7;
      double var20 = var3;
      double var18 = var1;
      Matrix3x2f var17 = var16;
      var10003./* $VF: Unable to resugar constructor */<init>(
         var10004, var10005, var33, var10007, var14 -> lambda$drawRoundedRectangle$2(var17, var18, var20, var22, var24, var26, var28, var29, var30, var14)
      );
      Ȼ var32 = var10002;
      IMixinGuiGraphics.getGuiRenderState();
      class_11246.method_70919(var32);
   }

   @Override
   public IFontRenderer getFontRenderer() {
      return this.ч;
   }

   @Override
   public void begin(Matrix3x2fStack var1) {
      Matrix3x2fStack var9 = var1;
      ű var8 = ű.ͱ;
      begin(var9, var8);
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
