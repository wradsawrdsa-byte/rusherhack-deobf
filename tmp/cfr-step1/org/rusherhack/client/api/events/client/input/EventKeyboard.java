/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventKeyboard
extends EventCancellable {
    private final int Ղ;
    private final int Ǒ;
    private final int Ȗ;
    private final int Σ;

    public int getKey() {
        return this.Σ;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public int getAction() {
        return this.Ǒ;
    }

    public EventKeyboard(int n, int n2, int n3, int n4) {
        int n5 = n4;
        EventKeyboard eventKeyboard = this;
        int[] nArray = EventMouse.ϋ();
        EventKeyboard eventKeyboard2 = eventKeyboard;
        EventKeyboard eventKeyboard3 = eventKeyboard;
        eventKeyboard3.Σ = n;
        eventKeyboard3.Ȗ = n2;
        eventKeyboard2.Ǒ = n3;
        eventKeyboard2.Ղ = n5;
        int[] nArray2 = nArray;
    }

    public int getScanCode() {
        return this.Ȗ;
    }

    public int getModifiers() {
        return this.Ղ;
    }
}

