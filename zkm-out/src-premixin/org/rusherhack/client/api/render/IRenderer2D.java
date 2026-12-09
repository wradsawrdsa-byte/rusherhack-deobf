package org.rusherhack.client.api.render;

import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;

public interface IRenderer2D extends IScissorable {
   boolean isBuilding();

   default void drawOutlinedRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      int var12 = var11;
      drawRectangle(var1, var3, var5, var7, var9, var10, var12);
   }

   void begin(GuiGraphics var1, IFontRenderer var2);

   default void drawRectangleOutline(double var1, double var3, double var5, double var7, float var9, int var10) {
      int var11 = var10;
      int var10006 = 3 >> 2;
      boolean var10008 = true;
      drawRectangle(var1, var3, var5, var7, var9, var10006, var11);
   }

   default void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, double var10) {
      IGraphic var28 = var1;
      double var18 = var10;
      float var19 = 1.0F;
      double var21 = var8;
      double var23 = var6;
      double var25 = var4;
      double var27 = var2;
      drawGraphicRectangle(var28, var27, var25, var23, var21, var19, var18);
   }

   default void drawCircleOutline(double var1, double var3, double var5, float var7, int var8) {
      int var9 = var8;
      int var10005 = 5 >> 3;
      boolean var10007 = true;
      drawCircle(var1, var3, var5, var7, var10005, var9);
   }

   default void drawRectangle(double var1, double var3, double var5, double var7, int var9) {
      int var10 = var9;
      int var10007 = 3 & 4;
      boolean var10009 = true;
      drawRectangle(var1, var3, var5, var7, 0.0F, var10, var10007);
   }

   default void drawCircle(double var1, double var3, double var5, int var7) {
      int var8 = var7;
      int var10006 = 2 & 5;
      boolean var10008 = true;
      drawCircle(var1, var3, var5, 0.0F, var8, var10006);
   }

   default void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, int var11) {
      int var12 = var11;
      int var10008 = 3 ^ 3;
      boolean var10010 = true;
      drawRoundedRectangle(var1, var3, var5, var7, var9, 0.0F, var12, var10008);
   }

   void drawEllipse(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

   void begin(Matrix3x2fStack var1);

   void drawLine(double var1, double var3, double var5, double var7, float var9, int var10);

   IFontRenderer getFontRenderer();

   void flushQueue();

   default void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8) {
      IGraphic var25 = var1;
      double var16 = 0.0;
      double var18 = var8;
      double var20 = var6;
      double var22 = var4;
      double var24 = var2;
      drawGraphicRectangle(var25, var24, var22, var20, var18, var16);
   }

   default void drawOutlinedCircle(double var1, double var3, double var5, float var7, int var8, int var9) {
      int var10 = var9;
      drawCircle(var1, var3, var5, var7, var8, var10);
   }

   void begin(Matrix3x2fStack var1, IFontRenderer var2);

   default void drawTriangleOutline(double var1, double var3, double var5, double var7, float var9, int var10) {
      int var11 = var10;
      int var10006 = 5 >> 3;
      boolean var10008 = true;
      drawTriangle(var1, var3, var5, var7, var9, var10006, var11);
   }

   void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, float var10, double var11);

   default void drawEllipse(double var1, double var3, double var5, double var7, int var9) {
      int var10 = var9;
      int var10007 = 5 >> 3;
      boolean var10009 = true;
      drawEllipse(var1, var3, var5, var7, 0.0F, var10, var10007);
   }

   void drawTriangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

   void begin(GuiGraphics var1);

   void drawRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

   void drawGradientRectangle(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14);

   default void drawTriangle(double var1, double var3, double var5, double var7, int var9) {
      int var10 = var9;
      int var10007 = 3 & 4;
      boolean var10009 = true;
      drawTriangle(var1, var3, var5, var7, 0.0F, var10, var10007);
   }

   default void drawOutlinedTriangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      int var12 = var11;
      drawTriangle(var1, var3, var5, var7, var9, var10, var12);
   }

   void end();

   default void drawCircle(double var1, double var3, double var5, float var7, int var8, int var9) {
      int var10 = var9;
      drawEllipse(var1, var3, var5, var5, var7, var8, var10);
   }

   void queue(Runnable var1);

   void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13);
}
