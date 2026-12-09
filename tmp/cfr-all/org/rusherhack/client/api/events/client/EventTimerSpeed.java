/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client;

import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.core.event.type.Event;

public final class EventTimerSpeed
extends Event {
    private boolean ї;
    private float ÿ;

    public float getSpeed() {
        return this.ÿ;
    }

    public boolean shouldOverrideTimer() {
        return this.ї;
    }

    public void setOverrideTimer(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        EventTimerSpeed eventTimerSpeed = this;
        eventTimerSpeed.ї = bl2 = bl3;
    }

    public void setSpeed(float f) {
        float f2;
        float f3 = f;
        EventTimerSpeed eventTimerSpeed = this;
        eventTimerSpeed.ÿ = f2 = f3;
    }

    public EventTimerSpeed(float f) {
        float f2;
        float f3 = f;
        EventTimerSpeed eventTimerSpeed = this;
        int[] nArray = EventUpdate.ɝ();
        EventTimerSpeed eventTimerSpeed2 = eventTimerSpeed;
        int n = 3 ^ 3;
        eventTimerSpeed2.ї = n;
        eventTimerSpeed2.ÿ = f2 = f3;
        int[] nArray2 = nArray;
    }
}

