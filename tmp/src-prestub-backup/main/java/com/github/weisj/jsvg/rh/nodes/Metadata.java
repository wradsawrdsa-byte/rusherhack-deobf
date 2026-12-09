/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.nodes;

import com.github.weisj.jsvg.rh.nodes.MetaSVGNode;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import org.jetbrains.annotations.NotNull;

@ElementCategories(value={Category.Descriptive})
@PermittedContent(any=true, charData=true)
public final class Metadata
extends MetaSVGNode {
    public static final String TAG = "metadata";

    @Override
    @NotNull
    public String tagName() {
        return TAG;
    }
}

