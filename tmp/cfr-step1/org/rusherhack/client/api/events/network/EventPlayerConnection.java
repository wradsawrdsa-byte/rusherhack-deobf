/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_640
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.events.network;

import java.util.UUID;
import net.minecraft.class_640;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.core.event.type.Event;

public final class EventPlayerConnection
extends Event {
    private final String Г;
    private final EventPlayerConnection$Action Ɔ;
    private final UUID Ţ;
    @Nullable
    private final class_640 ҁ;

    public EventPlayerConnection$Action getAction() {
        return this.Ɔ;
    }

    public UUID getUUID() {
        return this.Ţ;
    }

    public EventPlayerConnection(EventPlayerConnection$Action eventPlayerConnection$Action, UUID uUID, String string, @Nullable class_640 object) {
        EventPlayerConnection eventPlayerConnection = eventPlayerConnection2;
        EventPlayerConnection eventPlayerConnection2 = object;
        object = eventPlayerConnection;
        String string2 = EventPacket.î();
        Object object2 = object;
        Object object3 = object;
        object3.Ɔ = eventPlayerConnection$Action;
        object3.Ţ = uUID;
        object2.Г = string;
        object2.ҁ = eventPlayerConnection2;
        String string3 = string2;
    }

    public String getName() {
        return this.Г;
    }

    @Nullable
    public class_640 getPlayerInfo() {
        return this.ҁ;
    }
}

