/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class ɶ
extends EventCancellable {
    private static String[] Ũ;

    public static void ί(String[] stringArray) {
        Ũ = stringArray;
    }

    public static String[] Ü() {
        return Ũ;
    }

    static {
        if (ɶ.Ü() == null) {
            ɶ.ί(new String[2]);
        }
    }
}

