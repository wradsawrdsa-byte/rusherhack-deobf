/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.internal;

import org.rusherhack.core.event.type.Event;

public class EventRusherHack
extends Event {
    private static String[] Љ;

    public static void ɂ(String[] stringArray) {
        Љ = stringArray;
    }

    public static String[] Ѥ() {
        return Љ;
    }

    static {
        if (EventRusherHack.Ѥ() != null) {
            EventRusherHack.ɂ(new String[4]);
        }
    }
}

