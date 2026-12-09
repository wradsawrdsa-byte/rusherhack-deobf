/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.paint.impl;

import com.github.weisj.jsvg.rh.paint.SimplePaintSVGPaint;
import java.awt.Color;
import java.awt.Paint;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public final class AwtSVGPaint
implements SimplePaintSVGPaint {
    @NotNull
    private final Paint paint;

    public AwtSVGPaint(@NotNull Paint paint) {
        this.paint = paint;
    }

    @Override
    @NotNull
    public Paint paint() {
        return this.paint;
    }

    public boolean equals(Object o2) {
        if (this == o2) {
            return true;
        }
        if (!(o2 instanceof AwtSVGPaint)) {
            return false;
        }
        AwtSVGPaint that = (AwtSVGPaint)o2;
        return this.paint.equals(that.paint);
    }

    public int hashCode() {
        return Objects.hash(this.paint);
    }

    public String toString() {
        return "AwtSVGPaint{paint=" + this.formatPaint() + '}';
    }

    @NotNull
    private String formatPaint() {
        if (this.paint instanceof Color) {
            Color c2 = (Color)this.paint;
            return "Color{r=" + c2.getRed() + ",g=" + c2.getGreen() + ",b=" + c2.getBlue() + ",a=" + c2.getAlpha() + "}";
        }
        return this.paint.toString();
    }
}

