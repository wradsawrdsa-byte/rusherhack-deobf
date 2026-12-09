/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

import org.rusherhack.core.event.type.Event;

public abstract class EventRender
extends Event {
    private final float ә;
    private static int[] Ͷ;

    public float getPartialTicks() {
        return this.ә;
    }

    public EventRender(float f) {
        float f2 = f;
        EventRender eventRender = this;
        eventRender.ә = f2;
    }

    public static void ѿ(int[] nArray) {
        Ͷ = nArray;
    }

    public static int[] Ѿ() {
        return Ͷ;
    }

    static {
        if (EventRender.Ѿ() != null) {
            EventRender.ѿ(new int[1]);
        }
    }
}

