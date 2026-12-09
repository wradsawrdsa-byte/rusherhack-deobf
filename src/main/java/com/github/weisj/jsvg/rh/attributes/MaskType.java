/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.attributes;

import com.github.weisj.jsvg.rh.util.BlittableImage;
import com.github.weisj.jsvg.rh.util.ImageUtil;
import com.github.weisj.jsvg.rh.util.supplier.ImmutableSupplier;
import org.jetbrains.annotations.NotNull;

public enum MaskType {
    Luminance(() -> ImageUtil::createLuminosityBuffer),
    Alpha(() -> ImageUtil::createCompatibleTransparentImage);

    @NotNull
    private final ImmutableSupplier< BlittableImage.BufferSurfaceSupplier> bufferSurfaceSupplier;

    private MaskType(ImmutableSupplier<BlittableImage.BufferSurfaceSupplier> bufferSurfaceSupplier) {
        this.bufferSurfaceSupplier = bufferSurfaceSupplier;
    }

    @NotNull
    public BlittableImage.BufferSurfaceSupplier bufferSurface() {
        return this.bufferSurfaceSupplier.get();
    }
}

