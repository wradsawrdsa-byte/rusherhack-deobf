/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.errorprone.annotations.Immutable
 */
package com.github.weisj.jsvg.rh.renderer.animation;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

@Immutable
public final class AnimationState {
    public static final AnimationState NO_ANIMATION = new AnimationState(0L, 0L);
    private final long startTime;
    private final long currentTime;

    public AnimationState(long startTime, long currentTime) {
        this.startTime = startTime;
        this.currentTime = currentTime;
    }

    public long timestamp() {
        return this.currentTime - this.startTime;
    }

    public String toString() {
        return "AnimationState{startTime=" + this.startTime + ", currentTime=" + this.currentTime + '}';
    }

    public boolean equals(Object o2) {
        if (this == o2) {
            return true;
        }
        if (o2 == null || this.getClass() != o2.getClass()) {
            return false;
        }
        AnimationState that = (AnimationState)o2;
        return this.startTime == that.startTime && this.currentTime == that.currentTime;
    }

    public int hashCode() {
        return Objects.hash(this.startTime, this.currentTime);
    }
}

