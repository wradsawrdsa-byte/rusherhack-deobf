/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.nodes.filter;

import com.github.weisj.jsvg.rh.attributes.filter.BlendMode;
import com.github.weisj.jsvg.rh.nodes.animation.Animate;
import com.github.weisj.jsvg.rh.nodes.animation.MetaSVGNodeImpl;
import com.github.weisj.jsvg.rh.nodes.filter.AbstractCompositeFilterPrimitive;
import com.github.weisj.jsvg.rh.nodes.filter.BlendModeComposite;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import java.awt.Composite;
import org.jetbrains.annotations.NotNull;

@ElementCategories(value={Category.FilterPrimitive})
@PermittedContent(anyOf={Animate.class, MetaSVGNodeImpl.class})
public final class FeBlend
extends AbstractCompositeFilterPrimitive {
    public static final String TAG = "feblend";
    private Composite composite;

    @Override
    @NotNull
    public String tagName() {
        return TAG;
    }

    @Override
    public void build(@NotNull AttributeNode attributeNode) {
        super.build(attributeNode);
        BlendMode blendMode = attributeNode.getEnum("mode", BlendMode.Normal);
        this.composite = BlendModeComposite.create(blendMode);
    }

    @Override
    @NotNull
    protected Composite composite() {
        return this.composite;
    }
}

