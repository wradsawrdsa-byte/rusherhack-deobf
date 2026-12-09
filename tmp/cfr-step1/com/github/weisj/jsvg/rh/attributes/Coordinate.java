/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.attributes;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public final class Coordinate<T> {
    @NotNull
    private final T x;
    @NotNull
    private final T y;

    public Coordinate(@NotNull T x, @NotNull T y) {
        this.x = x;
        this.y = y;
    }

    @NotNull
    public T x() {
        return this.x;
    }

    @NotNull
    public T y() {
        return this.y;
    }

    public boolean equals(Object o2) {
        if (this == o2) {
            return true;
        }
        if (o2 == null || this.getClass() != o2.getClass()) {
            return false;
        }
        Coordinate that = (Coordinate)o2;
        return Objects.equals(this.x, that.x) && Objects.equals(this.y, that.y);
    }

    public int hashCode() {
        return Objects.hash(this.x, this.y);
    }

    public String toString() {
        return "Coordinate{x=" + this.x + ", y=" + this.y + '}';
    }
}

