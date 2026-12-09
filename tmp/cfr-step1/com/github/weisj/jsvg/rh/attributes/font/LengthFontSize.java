/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.attributes.font;

import com.github.weisj.jsvg.rh.attributes.font.FontSize;
import com.github.weisj.jsvg.rh.geometry.size.Length;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public final class LengthFontSize
implements FontSize {
    @NotNull
    private final Length size;

    public LengthFontSize(@NotNull Length size) {
        this.size = size;
    }

    @Override
    @NotNull
    public Length size(@NotNull Length parentSize) {
        return this.size;
    }

    public String toString() {
        return "LengthFontSize{size=" + this.size + '}';
    }

    public boolean equals(Object o2) {
        if (this == o2) {
            return true;
        }
        if (!(o2 instanceof LengthFontSize)) {
            return false;
        }
        LengthFontSize that = (LengthFontSize)o2;
        return this.size.equals(that.size);
    }

    public int hashCode() {
        return Objects.hashCode(this.size);
    }
}

