/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.nodes.filter;

import com.github.weisj.jsvg.rh.nodes.animation.Animate;
import com.github.weisj.jsvg.rh.nodes.animation.MetaSVGNodeImpl;
import com.github.weisj.jsvg.rh.nodes.filter.AbstractFilterPrimitive;
import com.github.weisj.jsvg.rh.nodes.filter.FilterContext;
import com.github.weisj.jsvg.rh.nodes.filter.FilterLayoutContext;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import org.jetbrains.annotations.NotNull;

@ElementCategories(value={Category.FilterPrimitive})
@PermittedContent(anyOf={Animate.class, MetaSVGNodeImpl.class})
public final class DummyFilterPrimitive
extends AbstractFilterPrimitive {
    @NotNull
    private final String tag;

    public DummyFilterPrimitive(@NotNull String tag) {
        this.tag = tag;
    }

    @Override
    @NotNull
    public String tagName() {
        return this.tag;
    }

    @Override
    public void layoutFilter(@NotNull RenderContext context, @NotNull FilterLayoutContext filterLayoutContext) {
        this.impl().saveLayoutResult(this.impl().layoutInput(filterLayoutContext), filterLayoutContext);
    }

    @Override
    public void applyFilter(@NotNull RenderContext context, @NotNull FilterContext filterContext) {
        this.impl().noop(filterContext);
    }
}

