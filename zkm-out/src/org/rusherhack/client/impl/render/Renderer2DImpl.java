package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.pip.GuiBannerResultRenderer;
import net.minecraft.client.gui.render.pip.GuiBookModelRenderer;
import net.minecraft.client.gui.render.pip.GuiEntityRenderer;
import net.minecraft.client.gui.render.pip.GuiProfilerChartRenderer;
import net.minecraft.client.gui.render.pip.GuiSignRenderer;
import net.minecraft.client.gui.render.pip.GuiSkinRenderer;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.resources.model.AtlasManager;
import com.mojang.blaze3d.textures.GpuSampler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.util.ARGB;
import net.minecraft.client.gui.GuiGraphics.ScissorStack;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.setting.Setting;

public final class Renderer2DImpl implements IRenderer2D {
   private final FeatureRenderDispatcher Module_F4C8D7;
   private IFontRenderer Rusherhack$45;
   private int PopupWindow$5;
   private final GuiRenderer C_01DF;
   public static final Renderer2DImpl EnumSetting$2 = new Renderer2DImpl();
   private boolean Rusherhack$55;
   private boolean C_0207;
   private GuiGraphics C_01F9;
   private final GuiRenderState member_02E2;
   private final SubmitNodeStorage member_0155;
   private static final Map e = new HashMap(13);

   @Override
   public void end() {
      String[] var3 = Render$20.member_021C();
      Renderer2DImpl var5 = this;
      if (var3 == null && !isBuilding()) {
         throw new IllegalStateException(RusherhackImpl15.method_02E4("{rA=Wh\\qQt[z"));
      }

      GuiGraphics var4 = var5.C_01F9;
      GuiGraphics var10000 = 3 ^ 3;
      int var10002 = 1;
      GuiGraphics var15 = var10000;

      while (true) {
         if (var10000 < var5.PopupWindow$5) {
            var15++;
            var10000 = var4;
            GuiGraphics.disableScissor();
            if (var3 == null) {
               continue;
            }
            break;
         }

         Renderer2DImpl var17 = var5;
         if (var3 == null) {
            if (var5.Rusherhack$45 != null) {
               IFontRenderer.end();
            }

            var17 = var5;
            Object var10 = null;
            var5.Rusherhack$45 = (IFontRenderer)var10;
            var15 = var5.Rusherhack$55;
            int var10004 = 3 >> 2;
            boolean var10006 = true;
            int var11 = var10004;
            var5.C_0207 = (var11 != 0);
            Object var12 = null;
            var5.C_01F9 = (GuiGraphics)var12;
            var10002 = 5 >> 3;
            boolean var19 = true;
            int var13 = var10002;
            var5.Rusherhack$55 = (var13 != 0);
         }

         int var10001 = 3 ^ 3;
         boolean var10003 = true;
         int var14 = var10001;
         var17.PopupWindow$5 = var14;
         var10000 = var15;
         break;
      }

      if (var10000 != false) {
         GpuBufferSlice var16;
         if ((var16 = RenderSystem.getShaderFog()) == null) {
            throw new IllegalStateException(PlayerMessage.$(";)\t%\r3H'\u0007&H#\u001d'\u000e$\u001aa\u00012H/\u00075H \u001e \u0001-\t#\u0004$"));
         }

         GuiRenderer.render(var16);
         GuiRenderer.incrementFrameNumber();
         SubmitNodeStorage.endFrame();
         FeatureRenderDispatcher.endFrame();
      }
   }

   @Override
   public void begin(GuiGraphics var1) {
      GuiGraphics var9 = var1;
      FontRendererImpl2 var8 = FontRendererImpl2.member_0371;
      begin(var9, var8);
   }

   @Override
   public void drawEllipse(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      float var23 = var9;
      Renderer2DImpl var27 = this;
      Matrix3x2f var10001 = new Matrix3x2f();
      this(GuiGraphics.pose());
      Matrix3x2f var14 = var10001;
      float var25 = (float)(var1 - var5);
      float var2 = (float)(var3 - var7);
      float var26 = (float)var5 * 2.0F;
      float var4 = (float)var7 * 2.0F;
      Render$11 var10002 = new Render$11();
      RenderPipeline var10003 = PipelineManager.C_0289;
      TextureSetup var10004 = TextureSetup.noTexture();
      GuiGraphics var10005 = var27.C_01F9;
      ScreenRectangle var10007 = ListHudElement$ListItem$4(var25, var2, var26, var4);
      int var22 = var11;
      int var21 = var10;
      float var20 = var23;
      float var19 = var26;
      float var18 = var4;
      float var17 = var2;
      float var16 = var25;
      Matrix3x2f var15 = var14;
      this(var10004, var10005, var27, var10007, var8 -> lambda$drawEllipse$4(var15, var16, var17, var18, var19, var20, var21, var22, var8));
      Render$11 var24 = var10002;
      IMixinGuiGraphics.getGuiRenderState();
      GuiRenderState.submitGuiElement(var24);
   }

   @Override
   public void drawGradientRectangle(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      int var31 = var13;
      Renderer2DImpl var34 = this;
      Matrix3x2f var10001 = new Matrix3x2f();
      this(GuiGraphics.pose());
      Matrix3x2f var17 = var10001;
      float var33 = (float)(var5 - var1);
      float var6 = (float)(var7 - var3);
      Render$11 var10002 = new Render$11();
      RenderPipeline var10003 = PipelineManager.member_01A5;
      TextureSetup var10004 = TextureSetup.noTexture();
      GuiGraphics var10005 = var34.C_01F9;
      ScreenRectangle var10007 = ListHudElement$ListItem$4(var1, var3, var9, var11);
      double var29 = var9;
      double var27 = var11;
      int var26 = var14;
      int var25 = var31;
      float var24 = var6;
      float var23 = var33;
      double var21 = var3;
      double var19 = var1;
      Matrix3x2f var18 = var17;
      this(var10004, var10005, var34, var10007, var13x -> lambda$drawGradientRectangle$0(var18, var19, var21, var23, var24, var25, var26, var27, var29, var13x));
      Render$11 var32 = var10002;
      IMixinGuiGraphics.getGuiRenderState();
      GuiRenderState.submitGuiElement(var32);
   }

   @Override
   public void drawLine(double var1, double var3, double var5, double var7, float var9, int var10) {
      Renderer2DImpl var20 = this;
      Render$20.member_021C();
      Matrix3x2f var10001 = new Matrix3x2f();
      this(GuiGraphics.pose());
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
      Render$11 var54 = new Render$11();
      RenderPipeline var10003 = PipelineManager.C_00CC;
      TextureSetup var10004 = TextureSetup.noTexture();
      GuiGraphics var10005 = var20.C_01F9;
      ScreenRectangle var10007 = ListHudElement$ListItem$4(var27, var29, var1, var3);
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
      this(var10004, var10005, var20, var10007, var10x -> lambda$drawLine$5(var31, var32, var33, var34, var35, var36, var37, var38, var39, var40, var10x));
      Render$11 var45 = var54;
      IMixinGuiGraphics.getGuiRenderState();
      GuiRenderState.submitGuiElement(var45);
   }

   private void Rusherhack$84(GuiGraphics var1, Matrix3x2fStack var2, IFontRenderer var3, boolean var4) {
      String[] var7 = Render$20.member_021C();
      GuiGraphics var17 = var1;
      Renderer2DImpl var18 = this;
      if (var7 == null) {
         if (isBuilding()) {
            throw new IllegalStateException(PlayerMessage.$(")-\u001a$\t%\u0011a\n4\u0001-\f(\u0006&"));
         }

         GuiGraphics var12 = var17;
         var18.C_01F9 = var12;
         IMixinGuiGraphics.setPose(var2);
         int var10006 = 3 & 4;
         int var13 = 5 >> 2;
         var18.C_0207 = (var13 != 0);
         boolean var14 = var4;
         var18.Rusherhack$55 = var14;
         boolean var10008 = true;
         int var15 = var10006;
         var18.PopupWindow$5 = var15;
         IFontRenderer var16 = var3;
         var18.Rusherhack$45 = var16;
      }

      if (var7 != null || var18.Rusherhack$45 != null) {
         IFontRenderer.begin(var17);
      }
   }

   public Renderer2DImpl() {
      Renderer2DImpl var3 = this;
      int var10002 = 5 >> 3;
      int var10008 = 3 ^ 3;
      int var10012 = 2 & 5;
      super();
      boolean var10014 = true;
      int var9 = var10012;
      var3.C_0207 = (var9 != 0);
      Object var10 = null;
      var3.C_01F9 = (GuiGraphics)var10;
      boolean var10010 = true;
      int var11 = var10008;
      var3.Rusherhack$55 = (var11 != 0);
      Object var12 = null;
      var3.Rusherhack$45 = (IFontRenderer)var12;
      var3.member_02E2 = new GuiRenderState();
      var3.member_0155 = new SubmitNodeStorage();
      boolean var10004 = true;
      int var13 = var10002;
      var3.PopupWindow$5 = var13;
      Minecraft.renderBuffers();
      class_4598 var14 = RenderBuffers.bufferSource();
      AtlasManager var4 = Minecraft.getAtlasManager();
      new FeatureRenderDispatcher();
      BlockRenderDispatcher var10009 = Minecraft.getBlockRenderer();
      this(Globals.mc, Minecraft.renderBuffers(), RenderBuffers.outlineBufferSource(), Globals.mc, Minecraft.renderBuffers(), RenderBuffers.crumblingBufferSource(), Globals.mc.font);
      var10009.Module_F4C8D7 = var14;
      GuiRenderer var15 = new GuiRenderer();
      GuiRenderState var10011 = var3.member_02E2;
      SubmitNodeStorage var10013 = var3.member_0155;
      FeatureRenderDispatcher var16 = var3.Module_F4C8D7;
      GuiEntityRenderer var10015 = new GuiEntityRenderer();
      this(Globals.mc, Minecraft.getEntityRenderDispatcher());
      this(var14, var10013, var16, var10015, List.of(var10015, new GuiSkinRenderer(var14), new GuiBookModelRenderer(var14), new GuiBannerResultRenderer(var14, var4), new GuiSignRenderer(var14, var4), new GuiProfilerChartRenderer(var14)));
      var15.C_01DF = var15;
   }

   @Override
   public void drawRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      float var27 = var9;
      Renderer2DImpl var29 = this;
      Matrix3x2f var10001 = new Matrix3x2f();
      this(GuiGraphics.pose());
      Matrix3x2f var14 = var10001;
      Render$11 var10002 = new Render$11();
      RenderPipeline var10003 = PipelineManager.member_042D;
      TextureSetup var10004 = TextureSetup.noTexture();
      GuiGraphics var10005 = var29.C_01F9;
      ScreenRectangle var10007 = ListHudElement$ListItem$4(var1, var3, var5, var7);
      int var26 = var11;
      int var25 = var10;
      float var24 = var27;
      double var22 = var5;
      double var20 = var7;
      double var18 = var3;
      double var16 = var1;
      Matrix3x2f var15 = var14;
      this(var10004, var10005, var29, var10007, var12 -> lambda$drawRectangle$1(var15, var16, var18, var20, var22, var24, var25, var26, var12));
      Render$11 var28 = var10002;
      IMixinGuiGraphics.getGuiRenderState();
      GuiRenderState.submitGuiElement(var28);
   }

   @Override
   public boolean isBuilding() {
      return this.C_0207;
   }

   @Override
   public void popScissorBox() {
      GuiGraphics var10002 = this.C_01F9;
      GuiGraphics.disableScissor();
      int var10006 = 2 ^ 3;
      int var7 = ((Renderer2DImpl)var10002).PopupWindow$5 - (2 ^ 3);
      ((Renderer2DImpl)var10002).PopupWindow$5 = var7;
      if (this.PopupWindow$5 < 0) {
         throw new IllegalStateException(RusherhackImpl15.method_02E4("{r\u0015nVtFnZoWrM=Ar\u0015mZm"));
      }
   }

   @Override
   public void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, float var10, double var11) {
      String[] var15 = Render$20.member_021C();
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
            if ((var15 != null || (this = RenderImpl.Module_BFD738(var1)) != null) && AutoCloseableImpl.method_0438() != null) {
               Minecraft.getTextureManager();
               AbstractTexture var17 = TextureManager.getTexture(AutoCloseableImpl.method_0438());
               Matrix3x2f var10005 = new Matrix3x2f();
               // [decompilation] dropped constructor call: ((Renderer2DImpl)var16).C_01F9.this(class_332.method_51448());
               Matrix3x2f var18 = var10005;
               float var10009 = IGraphic.getXOffset();
               float var19 = this / AutoCloseableImpl.member_0500();
               float var10010 = IGraphic.getYOffset();
               float var20 = this / AutoCloseableImpl.member_04DD();
               IGraphic.getXOffset();
               float var10012 = var1 + IGraphic.getWidth();
               float var21 = this / AutoCloseableImpl.member_0500();
               IGraphic.getYOffset();
               float var10014 = var1 + IGraphic.getHeight();
               float var60 = this / AutoCloseableImpl.member_04DD();
               int var61 = ARGB.b(var10);
               if (var11 <= 0.0) {
                  new Render$11();
                  GpuTextureView var62 = AbstractTexture.getTextureView();
                  GpuSampler var26 = AbstractTexture.getSampler();
                  TextureSetup var63 = TextureSetup.singleTexture((GpuTextureView)var17, var26);
                  GuiGraphics var64 = ((Renderer2DImpl)var16).C_01F9;
                  ScreenRectangle var65 = ListHudElement$ListItem$4(var2, var4, var6, var8);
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
                  this(var63, var64, (GuiGraphics)var16, var65, var14 -> lambda$drawGraphicRectangle$6(var28, var29, var31, var33, var34, var35, var36, var38, var39, var41, var14));
                  AbstractTexture var59 = var17;
                  IMixinGuiGraphics.getGuiRenderState();
                  GuiRenderState.submitGuiElement((GuiElementRenderState)var59);
                  return;
               }

               new Render$11();
               GpuTextureView var10019 = AbstractTexture.getTextureView();
               GpuSampler var27 = AbstractTexture.getSampler();
               TextureSetup var10020 = TextureSetup.singleTexture((GpuTextureView)var17, var27);
               GuiGraphics var10021 = ((Renderer2DImpl)var16).C_01F9;
               ScreenRectangle var10023 = ListHudElement$ListItem$4(var2, var4, var6, var8);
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
               this(var10020, var10021, (GuiGraphics)var16, var10023, var16x -> lambda$drawGraphicRectangle$7(var42, var43, var45, var47, var48, var49, var51, var53, var55, var56, var57, var16x));
               AbstractTexture var58 = var17;
               IMixinGuiGraphics.getGuiRenderState();
               GuiRenderState.submitGuiElement((GuiElementRenderState)var58);
               return;
            }

            return;
         }
      }
   }

   private ScreenRectangle ListHudElement$ListItem$4(double var1, double var3, double var5, double var7) {
      IMixinGuiGraphics.getScissorStack();
      ScreenRectangle var12 = class_8214.peek();
      Render$20.member_021C();
      int var15 = Mth.floor(var1);
      int var14 = Mth.floor(var3);
      int var17 = Mth.ceil(var1 + var5);
      int var2 = Mth.ceil(var3 + var7);
      new ScreenRectangle(var15, var14, var17 - var15, var2 - var14);
      ScreenRectangle var16 = ScreenRectangle.transformMaxBounds((Matrix3x2fc)GuiGraphics.pose());
      return var12 != null ? ScreenRectangle.intersection(var16) : var16;
   }

   @Override
   public void begin(GuiGraphics var1, IFontRenderer var2) {
      IFontRenderer var12 = var2;
      Matrix3x2fStack var10003 = GuiGraphics.pose();
      int var10005 = 2 & 5;
      boolean var10007 = true;
      int var9 = var10005;
      IFontRenderer var10 = var12;
      Matrix3x2fStack var11 = var10003;
      Rusherhack$84(var1, var11, var10, (var9 != 0));
   }

   @Override
   public void scissorBox(double var1, double var3, double var5, double var7) {
      GuiGraphics var10001 = this.C_01F9;
      GuiGraphics.enableScissor(
         Mth.floor(var1), Mth.floor(var3), Mth.ceil(var1 + var5), Mth.ceil(var3 + var7)
      );
      int var10005 = 3 & 5;
      int var15 = ((Renderer2DImpl)var10001).PopupWindow$5 + (3 & 5);
      ((Renderer2DImpl)var10001).PopupWindow$5 = var15;
   }

   @Override
   public void queue(Runnable var1) {
   }

   @Override
   public void drawTriangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      Renderer2DImpl var23 = this;
      Matrix3x2f var10001 = new Matrix3x2f();
      this(GuiGraphics.pose());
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
      Render$11 var10002 = new Render$11();
      RenderPipeline var10003 = PipelineManager.GlobalsImpl5;
      TextureSetup var10004 = TextureSetup.noTexture();
      GuiGraphics var10005 = var23.C_01F9;
      ScreenRectangle var10007 = ListHudElement$ListItem$4(var1, var3, var7, var21);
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
      this(var10004, var10005, var23, var10007, var12 -> lambda$drawTriangle$3(var24, var25, var26, var27, var29, var30, var31, var32, var33, var34, var35, var12));
      Render$11 var42 = var10002;
      Render$20.member_021C();
      GuiRenderState var45 = IMixinGuiGraphics.getGuiRenderState();
      GuiRenderState.submitGuiElement(var42);
      GuiRenderState var14 = var45;
      if (var14 != null) {
         Setting.member_01EC(false);
      }
   }

   @Override
   public void begin(Matrix3x2fStack var1, IFontRenderer var2) {
      Renderer2DImpl var6 = this;
      int var5 = (int)MouseHandler.getScaledXPos(Minecraft.getWindow());
      int var14 = (int)MouseHandler.getScaledYPos(Minecraft.getWindow());
      GuiGraphics var10005 = new GuiGraphics(Globals.mc, var6.member_02E2, var5, var14);
      int var11 = 3 & 5;
      IFontRenderer var12 = var2;
      Matrix3x2fStack var13 = var1;
      Rusherhack$84(var10005, var13, var12, (var11 != 0));
   }

   @Override
   public void flushQueue() {
   }

   @Override
   public void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13) {
      float var31 = var11;
      Renderer2DImpl var33 = this;
      Matrix3x2f var10001 = new Matrix3x2f();
      this(GuiGraphics.pose());
      Matrix3x2f var16 = var10001;
      Render$11 var10002 = new Render$11();
      RenderPipeline var10003 = PipelineManager.C_01EA;
      TextureSetup var10004 = TextureSetup.noTexture();
      GuiGraphics var10005 = var33.C_01F9;
      ScreenRectangle var10007 = ListHudElement$ListItem$4(var1, var3, var5, var7);
      int var30 = var13;
      int var29 = var12;
      float var28 = var31;
      double var26 = var9;
      double var24 = var5;
      double var22 = var7;
      double var20 = var3;
      double var18 = var1;
      Matrix3x2f var17 = var16;
      this(var10004, var10005, var33, var10007, var14 -> lambda$drawRoundedRectangle$2(var17, var18, var20, var22, var24, var26, var28, var29, var30, var14));
      Render$11 var32 = var10002;
      IMixinGuiGraphics.getGuiRenderState();
      GuiRenderState.submitGuiElement(var32);
   }

   @Override
   public IFontRenderer getFontRenderer() {
      return this.Rusherhack$45;
   }

   @Override
   public void begin(Matrix3x2fStack var1) {
      Matrix3x2fStack var9 = var1;
      FontRendererImpl2 var8 = FontRendererImpl2.member_0371;
      begin(var9, var8);
   }

   private static IllegalStateException keyCodec(IllegalStateException var0) {
      return var0;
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
