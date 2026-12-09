/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.parser.resources.impl;

import com.github.weisj.jsvg.rh.SVGDocument;
import com.github.weisj.jsvg.rh.parser.resources.RenderableResource;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import com.github.weisj.jsvg.rh.renderer.output.Output;
import com.github.weisj.jsvg.rh.view.FloatSize;
import java.awt.geom.AffineTransform;
import org.jetbrains.annotations.NotNull;

public class SVGResource
implements RenderableResource {
    @NotNull
    private final SVGDocument document;

    public SVGResource(@NotNull SVGDocument document) {
        this.document = document;
    }

    @Override
    @NotNull
    public FloatSize intrinsicSize(@NotNull RenderContext context) {
        return this.document.size();
    }

    @Override
    public void render(@NotNull Output output, @NotNull RenderContext context, @NotNull AffineTransform imgTransform) {
        output.applyTransform(imgTransform);
        this.document.renderWithPlatform(context.platformSupport(), output, null);
    }
}

