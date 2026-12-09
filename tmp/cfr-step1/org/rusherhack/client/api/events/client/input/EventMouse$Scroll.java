/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.api.utils.InputUtils;

public final class EventMouse$Scroll
extends EventMouse {
    private final double Ū;
    private final double ǡ;

    public double getScrollDeltaX() {
        return this.Ū;
    }

    public EventMouse$Scroll(double d2, double d3) {
        EventMouse$Scroll eventMouse$Scroll = this;
        super(InputUtils.getMouseX(), InputUtils.getMouseY());
        eventMouse$Scroll.Ū = d2;
        eventMouse$Scroll.ǡ = d3;
    }

    public double getScrollDeltaY() {
        return this.ǡ;
    }
}

