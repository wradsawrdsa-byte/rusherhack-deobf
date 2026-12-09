/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.nodes.filter;

import com.github.weisj.jsvg.rh.attributes.filter.FilterChannelKey;
import com.github.weisj.jsvg.rh.nodes.filter.AbstractFilterPrimitive;
import com.github.weisj.jsvg.rh.nodes.filter.FilterContext;
import com.github.weisj.jsvg.rh.nodes.filter.FilterLayoutContext;
import com.github.weisj.jsvg.rh.nodes.filter.FilterPrimitive;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import org.jetbrains.annotations.NotNull;

abstract class ChainedFilterPrimitive
extends AbstractFilterPrimitive
implements FilterPrimitive {
    protected final FilterChannelKey outerLastResult = new OuterLastResult();

    ChainedFilterPrimitive() {
    }

    @NotNull
    protected abstract @NotNull FilterPrimitive  [] primitives();

    @Override
    public void layoutFilter(@NotNull RenderContext context, @NotNull FilterLayoutContext filterLayoutContext) {
        filterLayoutContext.resultChannels().addResult(this.outerLastResult, this.impl().layoutInput(filterLayoutContext));
        for (FilterPrimitive primitive : this.primitives()) {
            primitive.layoutFilter(context, filterLayoutContext);
        }
    }

    @Override
    public void applyFilter(@NotNull RenderContext context, @NotNull FilterContext filterContext) {
        filterContext.resultChannels().addResult(this.outerLastResult, this.impl().inputChannel(filterContext));
        for (FilterPrimitive primitive : this.primitives()) {
            primitive.applyFilter(context, filterContext);
        }
    }

    private static final class OuterLastResult
    implements FilterChannelKey {
        private final String key = "outer-last-result-" + this.hashCode();

        private OuterLastResult() {
        }

        @Override
        @NotNull
        public Object key() {
            return this.key;
        }
    }
}

