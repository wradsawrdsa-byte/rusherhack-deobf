/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.core.event.stage.Stage;

public final class EventMouse$Key
extends EventMouse {
    private final int ʱ;
    private final int έ;
    private final int ǩ;

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public int getAction() {
        return this.ʱ;
    }

    public int getButton() {
        return this.ǩ;
    }

    public EventMouse$Key(int n, int n2, int n3) {
        int n4 = n3;
        EventMouse$Key eventMouse$Key = this;
        int[] nArray = EventMouse.ϋ();
        EventMouse$Key eventMouse$Key2 = eventMouse$Key;
        super(InputUtils.getMouseX(), InputUtils.getMouseY());
        eventMouse$Key.ǩ = n;
        eventMouse$Key2.ʱ = n2;
        eventMouse$Key2.έ = n4;
        int[] nArray2 = nArray;
    }

    public int getModifiers() {
        return this.έ;
    }
}

