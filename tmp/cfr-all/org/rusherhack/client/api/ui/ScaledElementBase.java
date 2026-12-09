/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui;

import org.rusherhack.client.api.ui.ElementBase;

public abstract class ScaledElementBase
extends ElementBase {
    public double getScaledHeight() {
        ScaledElementBase scaledElementBase = this;
        double d2 = ElementBase.getHeight();
        return (double)(this * ScaledElementBase.getScale());
    }

    public double getScaledWidth() {
        ScaledElementBase scaledElementBase = this;
        double d2 = ElementBase.getWidth();
        return (double)(this * ScaledElementBase.getScale());
    }

    public double getScale() {
        return 1.0;
    }
}

