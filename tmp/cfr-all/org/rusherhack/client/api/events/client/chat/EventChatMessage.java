/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.chat;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventChatMessage
extends EventCancellable {
    private String Ȧ;

    public EventChatMessage(String object) {
        Object object2;
        EventChatMessage eventChatMessage = object3;
        Object object3 = object;
        object = eventChatMessage;
        ((EventCancellable)object)();
        ((EventChatMessage)object).Ȧ = object2 = object3;
    }

    public void setMessage(String object) {
        Object object2;
        EventChatMessage eventChatMessage = object3;
        Object object3 = object;
        object = eventChatMessage;
        ((EventChatMessage)object).Ȧ = object2 = object3;
    }

    public String getMessage() {
        return this.Ȧ;
    }
}

