/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package com.github.weisj.jsvg.rh.renderer.output.impl;

import com.github.weisj.jsvg.rh.paint.SVGPaint;
import org.jetbrains.annotations.Nullable;

public interface CurrentColorProvider {
    @Nullable
    public SVGPaint currentColor();
}

