/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.geometry.util;

import com.github.weisj.jsvg.rh.geometry.util.GeometryUtil;
import java.awt.geom.AffineTransform;
import org.jetbrains.annotations.NotNull;

final class TransformUtil {
    private TransformUtil() {
    }

    @NotNull
    static AffineTransform interpolate(@NotNull AffineTransform a, @NotNull AffineTransform b2, float t) {
        double[] aEntries = new double[6];
        double[] bEntries = new double[6];
        a.getMatrix(aEntries);
        b2.getMatrix(bEntries);
        for (int i = 0; i < aEntries.length; ++i) {
            aEntries[i] = GeometryUtil.lerp(t, aEntries[i], bEntries[i]);
        }
        return new AffineTransform(aEntries);
    }
}

