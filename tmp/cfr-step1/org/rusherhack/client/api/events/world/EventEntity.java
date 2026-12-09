/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package org.rusherhack.client.api.events.world;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventEntity
extends EventCancellable {
    private final class_1297 º;
    private static int[] Ǒ;

    public EventEntity(class_1297 object) {
        EventEntity eventEntity = eventEntity2;
        EventEntity eventEntity2 = object;
        object = eventEntity;
        object.º = eventEntity2;
    }

    public class_1297 getEntity() {
        return this.º;
    }

    public static void Ɔ(int[] nArray) {
        Ǒ = nArray;
    }

    public static int[] Ж() {
        return Ǒ;
    }

    static {
        if (EventEntity.Ж() == null) {
            EventEntity.Ɔ(new int[4]);
        }
    }
}

