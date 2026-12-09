/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.nodes.prototype;

import com.github.weisj.jsvg.rh.attributes.font.MeasurableFontSpec;
import com.github.weisj.jsvg.rh.nodes.prototype.HasFontContext;
import com.github.weisj.jsvg.rh.nodes.prototype.HasFontRenderContext;
import com.github.weisj.jsvg.rh.nodes.prototype.HasPaintContext;
import com.github.weisj.jsvg.rh.nodes.prototype.Mutator;
import com.github.weisj.jsvg.rh.renderer.impl.context.FontRenderContext;
import com.github.weisj.jsvg.rh.renderer.impl.context.PaintContext;
import org.jetbrains.annotations.NotNull;

public interface HasContext
extends HasPaintContext,
HasFontContext,
HasFontRenderContext {

    public static interface ByDelegate
    extends HasContext {
        @NotNull
        public HasContext contextDelegate();

        @Override
        @NotNull
        default public Mutator<MeasurableFontSpec> fontSpec() {
            return this.contextDelegate().fontSpec();
        }

        @Override
        @NotNull
        default public FontRenderContext fontRenderContext() {
            return this.contextDelegate().fontRenderContext();
        }

        @Override
        @NotNull
        default public Mutator<PaintContext> paintContext() {
            return this.contextDelegate().paintContext();
        }
    }
}

