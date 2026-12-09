/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventUpdate
extends Event {
    private static int[] Ҙ;

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public static void ձ(int[] nArray) {
        Ҙ = nArray;
    }

    public static int[] ɝ() {
        return Ҙ;
    }

    static {
        if (EventUpdate.ɝ() != null) {
            EventUpdate.ձ(new int[4]);
        }
    }
}

