/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.errorprone.annotations.Immutable
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.animation.time;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

@Immutable
public final class Duration
implements Comparable<Duration> {
    public static final long INDEFINITE_RAW = Long.MAX_VALUE;
    @NotNull
    public static final Duration INDEFINITE = new Duration(Long.MAX_VALUE);
    public static final Duration ZERO = new Duration(0L);
    private final long milliseconds;

    public Duration(long milliseconds) {
        this.milliseconds = milliseconds;
    }

    public long milliseconds() {
        return this.milliseconds;
    }

    public boolean equals(Object o2) {
        if (this == o2) {
            return true;
        }
        if (o2 == null || this.getClass() != o2.getClass()) {
            return false;
        }
        Duration duration = (Duration)o2;
        return this.milliseconds == duration.milliseconds;
    }

    public int hashCode() {
        return Objects.hash(this.milliseconds);
    }

    public boolean isIndefinite() {
        return this.milliseconds == Long.MAX_VALUE;
    }

    @NotNull
    public Duration plus(@NotNull Duration duration) {
        if (duration.isIndefinite() || this.isIndefinite()) {
            return INDEFINITE;
        }
        return new Duration(this.milliseconds + duration.milliseconds);
    }

    @NotNull
    public Duration minus(@NotNull Duration duration) {
        if (duration.isIndefinite() || this.isIndefinite()) {
            return INDEFINITE;
        }
        return new Duration(this.milliseconds - duration.milliseconds);
    }

    @Override
    public int compareTo(@NotNull Duration o2) {
        return Long.compare(this.milliseconds, o2.milliseconds);
    }

    public String toString() {
        return "Duration{milliseconds=" + this.milliseconds + '}';
    }
}

