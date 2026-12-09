/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.nodes;

import com.github.weisj.jsvg.rh.nodes.Anchor;
import com.github.weisj.jsvg.rh.nodes.ClipPath;
import com.github.weisj.jsvg.rh.nodes.Image;
import com.github.weisj.jsvg.rh.nodes.Marker;
import com.github.weisj.jsvg.rh.nodes.Mask;
import com.github.weisj.jsvg.rh.nodes.Pattern;
import com.github.weisj.jsvg.rh.nodes.SVGNode;
import com.github.weisj.jsvg.rh.nodes.Style;
import com.github.weisj.jsvg.rh.nodes.View;
import com.github.weisj.jsvg.rh.nodes.container.CommonRenderableContainerNode;
import com.github.weisj.jsvg.rh.nodes.filter.Filter;
import com.github.weisj.jsvg.rh.nodes.prototype.ShapedContainer;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import com.github.weisj.jsvg.rh.nodes.text.Text;
import org.jetbrains.annotations.NotNull;

@ElementCategories(value={Category.Container, Category.Structural})
@PermittedContent(categories={Category.Animation, Category.Descriptive, Category.Shape, Category.Structural, Category.Gradient}, anyOf={Anchor.class, ClipPath.class, Filter.class, Image.class, Mask.class, Marker.class, Pattern.class, Style.class, Text.class, View.class})
public final class Group
extends CommonRenderableContainerNode
implements ShapedContainer<SVGNode> {
    public static final String TAG = "g";

    @Override
    @NotNull
    public String tagName() {
        return TAG;
    }
}

