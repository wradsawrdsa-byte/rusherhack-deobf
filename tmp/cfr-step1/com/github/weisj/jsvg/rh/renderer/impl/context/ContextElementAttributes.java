/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.renderer.impl.context;

import com.github.weisj.jsvg.rh.paint.SVGPaint;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public final class ContextElementAttributes {
    @NotNull
    public final SVGPaint fillPaint;
    @NotNull
    public final SVGPaint strokePaint;

    public ContextElementAttributes(@NotNull SVGPaint fillPaint, @NotNull SVGPaint strokePaint) {
        this.fillPaint = fillPaint;
        this.strokePaint = strokePaint;
    }

    public boolean equals(Object o2) {
        if (this == o2) {
            return true;
        }
        if (!(o2 instanceof ContextElementAttributes)) {
            return false;
        }
        ContextElementAttributes that = (ContextElementAttributes)o2;
        return this.fillPaint.equals(that.fillPaint) && this.strokePaint.equals(that.strokePaint);
    }

    public int hashCode() {
        return Objects.hash(this.fillPaint, this.strokePaint);
    }

    public String toString() {
        return "ContextElementAttributes{fillPaint=" + this.fillPaint + ", strokePaint=" + this.strokePaint + '}';
    }
}

