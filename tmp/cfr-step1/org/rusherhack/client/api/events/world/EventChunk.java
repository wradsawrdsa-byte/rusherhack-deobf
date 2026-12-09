/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 */
package org.rusherhack.client.api.events.world;

import net.minecraft.class_1923;
import org.rusherhack.core.event.type.Event;

public abstract class EventChunk
extends Event {
    private final class_1923 Φ;

    public class_1923 getChunkPos() {
        return this.Φ;
    }

    public EventChunk(class_1923 object) {
        EventChunk eventChunk = eventChunk2;
        EventChunk eventChunk2 = object;
        object = eventChunk;
        object.Φ = eventChunk2;
    }
}

