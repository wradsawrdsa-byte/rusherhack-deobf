/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.geometry;

import com.github.weisj.jsvg.rh.attributes.value.Value;
import com.github.weisj.jsvg.rh.geometry.AWTSVGShape;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import com.github.weisj.jsvg.rh.renderer.impl.context.RenderContextAccessor;
import java.awt.geom.Path2D;
import org.jetbrains.annotations.NotNull;

public final class FillRuleAwareAWTSVGShape
extends AWTSVGShape<Path2D> {
    public FillRuleAwareAWTSVGShape(@NotNull Value<Path2D> shape) {
        super(shape);
    }

    @Override
    @NotNull
    public Path2D shape(@NotNull RenderContext context, boolean validate) {
        Path2D shape = (Path2D)super.shape(context, validate);
        shape.setWindingRule(RenderContextAccessor.instance().fillRule((RenderContext)context).awtWindingRule);
        return shape;
    }
}

