/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.input;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventMouse
extends EventCancellable {
    private final double б;
    private final double ʉ;
    private static int[] ͱ;

    public double getMouseY() {
        return this.ʉ;
    }

    public double getMouseX() {
        return this.б;
    }

    public EventMouse(double d2, double d3) {
        EventMouse eventMouse = this;
        eventMouse.б = d2;
        eventMouse.ʉ = d3;
    }

    public static void ű(int[] nArray) {
        ͱ = nArray;
    }

    public static int[] ϋ() {
        return ͱ;
    }

    static {
        if (EventMouse.ϋ() != null) {
            EventMouse.ű(new int[4]);
        }
    }
}

