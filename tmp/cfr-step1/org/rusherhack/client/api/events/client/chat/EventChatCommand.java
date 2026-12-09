/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.chat;

import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventChatCommand
extends EventCancellable {
    private String ͺ;

    public String getCommand() {
        return this.ͺ;
    }

    public void setCommand(String object) {
        Object object2;
        EventChatCommand eventChatCommand = object3;
        Object object3 = object;
        object = eventChatCommand;
        ((EventChatCommand)object).ͺ = object2 = object3;
    }

    public EventChatCommand(String object) {
        Object object2;
        EventChatCommand eventChatCommand = object3;
        Object object3 = object;
        object = eventChatCommand;
        ((EventCancellable)object)();
        ((EventChatCommand)object).ͺ = object2 = object3;
        Setting[] settingArray = EventAddChat.Ԕ();
    }
}

