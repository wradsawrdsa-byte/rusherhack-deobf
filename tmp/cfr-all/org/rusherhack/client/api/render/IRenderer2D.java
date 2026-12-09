/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.api.render;

import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;

public interface IRenderer2D
extends IScissorable {
    public boolean isBuilding();

    default public void drawOutlinedRectangle(double d2, double d3, double d4, double d5, float f, int n, int n2) {
        IRenderer2D iRenderer2D;
        int n3 = n2;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawRectangle(d2, d3, d4, d5, f, n, n3);
    }

    public void begin(class_332 var1, IFontRenderer var2);

    default public void drawRectangleOutline(double d2, double d3, double d4, double d5, float f, int n) {
        IRenderer2D iRenderer2D;
        int n2 = n;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawRectangle(d2, d3, d4, d5, f, 3 >> 2, n2);
    }

    default public void drawGraphicRectangle(IGraphic object, double d2, double d3, double d4, double d5, double d6) {
        IRenderer2D iRenderer2D = object2;
        Object object2 = object;
        Object object3 = object = iRenderer2D;
        double d7 = d6;
        float f = 1.0f;
        double d8 = d5;
        double d9 = d4;
        double d10 = d3;
        double d11 = d2;
        IRenderer2D.drawGraphicRectangle((IGraphic)object2, d11, d10, d9, d8, f, d7);
    }

    default public void drawCircleOutline(double d2, double d3, double d4, float f, int n) {
        IRenderer2D iRenderer2D;
        int n2 = n;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawCircle(d2, d3, d4, f, 5 >> 3, n2);
    }

    default public void drawRectangle(double d2, double d3, double d4, double d5, int n) {
        IRenderer2D iRenderer2D;
        int n2 = n;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawRectangle(d2, d3, d4, d5, 0.0f, n2, 3 & 4);
    }

    default public void drawCircle(double d2, double d3, double d4, int n) {
        IRenderer2D iRenderer2D;
        int n2 = n;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawCircle(d2, d3, d4, 0.0f, n2, 2 & 5);
    }

    default public void drawRoundedRectangle(double d2, double d3, double d4, double d5, double d6, int n) {
        IRenderer2D iRenderer2D;
        int n2 = n;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawRoundedRectangle(d2, d3, d4, d5, d6, 0.0f, n2, 3 ^ 3);
    }

    public void drawEllipse(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

    public void begin(Matrix3x2fStack var1);

    public void drawLine(double var1, double var3, double var5, double var7, float var9, int var10);

    public IFontRenderer getFontRenderer();

    public void flushQueue();

    default public void drawGraphicRectangle(IGraphic object, double d2, double d3, double d4, double d5) {
        IRenderer2D iRenderer2D = object2;
        Object object2 = object;
        Object object3 = object = iRenderer2D;
        double d6 = 0.0;
        double d7 = d5;
        double d8 = d4;
        double d9 = d3;
        double d10 = d2;
        IRenderer2D.drawGraphicRectangle((IGraphic)object2, d10, d9, d8, d7, d6);
    }

    default public void drawOutlinedCircle(double d2, double d3, double d4, float f, int n, int n2) {
        IRenderer2D iRenderer2D;
        int n3 = n2;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawCircle(d2, d3, d4, f, n, n3);
    }

    public void begin(Matrix3x2fStack var1, IFontRenderer var2);

    default public void drawTriangleOutline(double d2, double d3, double d4, double d5, float f, int n) {
        IRenderer2D iRenderer2D;
        int n2 = n;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawTriangle(d2, d3, d4, d5, f, 5 >> 3, n2);
    }

    public void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, float var10, double var11);

    default public void drawEllipse(double d2, double d3, double d4, double d5, int n) {
        IRenderer2D iRenderer2D;
        int n2 = n;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawEllipse(d2, d3, d4, d5, 0.0f, n2, 5 >> 3);
    }

    public void drawTriangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

    public void begin(class_332 var1);

    public void drawRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

    public void drawGradientRectangle(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14);

    default public void drawTriangle(double d2, double d3, double d4, double d5, int n) {
        IRenderer2D iRenderer2D;
        int n2 = n;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawTriangle(d2, d3, d4, d5, 0.0f, n2, 3 & 4);
    }

    default public void drawOutlinedTriangle(double d2, double d3, double d4, double d5, float f, int n, int n2) {
        IRenderer2D iRenderer2D;
        int n3 = n2;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        IRenderer2D.drawTriangle(d2, d3, d4, d5, f, n, n3);
    }

    public void end();

    default public void drawCircle(double d2, double d3, double d4, float f, int n, int n2) {
        IRenderer2D iRenderer2D;
        int n3 = n2;
        IRenderer2D iRenderer2D2 = iRenderer2D = this;
        double d5 = d4;
        IRenderer2D.drawEllipse(d2, d3, d5, d5, f, n, n3);
    }

    public void queue(Runnable var1);

    public void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13);
}

