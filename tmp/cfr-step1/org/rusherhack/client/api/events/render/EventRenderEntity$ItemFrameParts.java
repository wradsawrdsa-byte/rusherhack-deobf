/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts$Part;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity$ItemFrameParts
extends EventCancellable {
    private final EventRenderEntity$ItemFrameParts$Part Ɲ;

    public EventRenderEntity$ItemFrameParts(EventRenderEntity$ItemFrameParts$Part object) {
        EventRenderEntity$ItemFrameParts eventRenderEntity$ItemFrameParts = object2;
        Object object2 = object;
        object = eventRenderEntity$ItemFrameParts;
        ((EventRenderEntity$ItemFrameParts)object).Ɲ = object2;
    }

    public EventRenderEntity$ItemFrameParts$Part getPart() {
        return this.Ɲ;
    }
}

