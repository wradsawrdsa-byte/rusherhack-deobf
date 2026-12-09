/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.github.weisj.jsvg.rh.nodes;

import com.github.weisj.jsvg.rh.geometry.path.BezierPathCommand;
import com.github.weisj.jsvg.rh.geometry.path.PathParser;
import com.github.weisj.jsvg.rh.geometry.size.Percentage;
import com.github.weisj.jsvg.rh.nodes.AbstractSVGNode;
import com.github.weisj.jsvg.rh.nodes.animation.Animate;
import com.github.weisj.jsvg.rh.nodes.animation.MetaSVGNodeImpl;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import com.github.weisj.jsvg.rh.parser.PaintParser;
import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import com.github.weisj.jsvg.rh.util.ColorUtil;
import java.awt.Color;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ElementCategories(value={Category.Gradient})
@PermittedContent(anyOf={Animate.class, MetaSVGNodeImpl.class})
public final class Stop
extends AbstractSVGNode {
    public static final String TAG = "stop";
    @NotNull
    private Color color = PaintParser.DEFAULT_COLOR;
    private Percentage offset;
    @Nullable
    private BezierPathCommand path;

    @Override
    @NotNull
    public String tagName() {
        return TAG;
    }

    @NotNull
    public Color color() {
        return this.color;
    }

    @NotNull
    public Percentage offset() {
        return this.offset;
    }

    @Nullable
    public BezierPathCommand bezierCommand() {
        return this.path;
    }

    @Override
    public void build(@NotNull AttributeNode attributeNode) {
        super.build(attributeNode);
        Color c = attributeNode.getColor("stop-color");
        float opacity = attributeNode.getPercentage("stop-opacity", new Percentage((float)c.getAlpha() / 255.0f)).value();
        this.color = ColorUtil.withAlpha(c, opacity);
        this.offset = attributeNode.getPercentage("offset", Percentage.ZERO);
        String pathData = attributeNode.getValue("path");
        this.path = pathData != null ? new PathParser(pathData).parseMeshCommand() : null;
    }

    @Override
    public String toString() {
        return "Stop{color=" + this.color + ", offset=" + this.offset + '}';
    }
}

