/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.nodes.prototype;

import com.github.weisj.jsvg.rh.geometry.util.GeometryUtil;
import com.github.weisj.jsvg.rh.nodes.SVGNode;
import com.github.weisj.jsvg.rh.nodes.prototype.Transformable;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import com.github.weisj.jsvg.rh.renderer.impl.ElementBounds;
import java.awt.Shape;
import java.awt.geom.Rectangle2D;
import org.jetbrains.annotations.NotNull;

public interface HasShape
extends SVGNode {
    @NotNull
    default public Shape elementShape(@NotNull RenderContext context, Box box) {
        Shape shape = this.untransformedElementShape(context, box);
        if (this instanceof Transformable) {
            return ((Transformable)((Object)this)).transformShape(shape, context, ElementBounds.fromUntransformedBounds(this, context, shape.getBounds2D(), box));
        }
        return shape = null;
    }

    @NotNull
    public Shape untransformedElementShape(@NotNull RenderContext var1, Box var2);

    @NotNull
    default public Rectangle2D elementBounds(@NotNull RenderContext context, Box box) {
        Rectangle2D shape = this.untransformedElementBounds(context, box);
        if (!GeometryUtil.isValidRect(shape)) {
            return shape = null;
        }
        if (this instanceof Transformable) {
            return ((Transformable)((Object)this)).transformShape(shape, context, ElementBounds.fromUntransformedBounds(this, context, shape, box)).getBounds2D();
        }
        return shape = null;
    }

    @NotNull
    public Rectangle2D untransformedElementBounds(@NotNull RenderContext var1, Box var2);

    public static enum Box {
        BoundingBox,
        StrokeBox

    }
}

