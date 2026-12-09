/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.MustBeInvokedByOverriders
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.nodes;

import com.github.weisj.jsvg.rh.nodes.AbstractSVGNode;
import com.github.weisj.jsvg.rh.nodes.prototype.HasGeometryContext;
import com.github.weisj.jsvg.rh.nodes.prototype.Renderable;
import com.github.weisj.jsvg.rh.nodes.prototype.impl.HasGeometryContextImpl;
import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.NotNull;

public abstract class RenderableSVGNode
extends AbstractSVGNode
implements Renderable,
HasGeometryContext.ByDelegate {
    private boolean isVisible;
    private HasGeometryContext geometryContext;

    @Override
    public boolean isVisible(@NotNull RenderContext context) {
        return this.isVisible && context.rawOpacity() > 0.0f;
    }

    @Override
    @NotNull
    public HasGeometryContext geometryContextDelegate() {
        return this.geometryContext;
    }

    @Override
    @MustBeInvokedByOverriders
    public void build(@NotNull AttributeNode attributeNode) {
        super.build(attributeNode);
        this.isVisible = this.parseIsVisible(attributeNode);
        this.geometryContext = HasGeometryContextImpl.parse(attributeNode);
    }
}

