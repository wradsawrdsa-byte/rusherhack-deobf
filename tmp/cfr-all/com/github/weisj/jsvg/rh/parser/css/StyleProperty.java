/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.errorprone.annotations.Immutable
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.parser.css;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

@Immutable
public final class StyleProperty {
    @NotNull
    private final String name;
    @NotNull
    private final String value;

    public StyleProperty(@NotNull String name, @NotNull String value) {
        this.name = name;
        this.value = value;
    }

    @NotNull
    public String name() {
        return this.name;
    }

    @NotNull
    public String value() {
        return this.value;
    }

    public boolean equals(Object o2) {
        if (this == o2) {
            return true;
        }
        if (o2 == null || this.getClass() != o2.getClass()) {
            return false;
        }
        StyleProperty that = (StyleProperty)o2;
        return this.name.equals(that.name) && this.value.equals(that.value);
    }

    public int hashCode() {
        return Objects.hash(this.name, this.value);
    }

    public String toString() {
        return "StyleProperty{name='" + this.name + '\'' + ", value='" + this.value + '\'' + '}';
    }
}

