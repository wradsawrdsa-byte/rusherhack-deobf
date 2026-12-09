/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client;

import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventQuit
extends EventCancellable {
    private final EventQuit$Reason ʎ;

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }

    public EventQuit(EventQuit$Reason object) {
        EventQuit eventQuit = object2;
        Object object2 = object;
        object = eventQuit;
        int[] nArray = EventUpdate.ɝ();
        ((EventQuit)object).ʎ = object2;
        int[] nArray2 = nArray;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public EventQuit$Reason getReason() {
        return this.ʎ;
    }
}

