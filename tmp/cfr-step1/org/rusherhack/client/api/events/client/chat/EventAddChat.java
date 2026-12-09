/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.api.events.client.chat;

import net.minecraft.class_2561;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventAddChat
extends EventCancellable {
    private class_2561 ǵ;
    private static Setting[] ŏ;

    public EventAddChat(class_2561 object) {
        EventAddChat eventAddChat = eventAddChat2;
        EventAddChat eventAddChat2 = object;
        object = eventAddChat;
        Setting[] settingArray = EventAddChat.Ԕ();
        EventAddChat eventAddChat3 = eventAddChat2;
        ((EventAddChat)object).ǵ = eventAddChat3;
        Setting[] settingArray2 = settingArray;
    }

    public void setChatComponent(class_2561 object) {
        EventAddChat eventAddChat = eventAddChat2;
        EventAddChat eventAddChat2 = object;
        object = eventAddChat;
        EventAddChat eventAddChat3 = eventAddChat2;
        ((EventAddChat)object).ǵ = eventAddChat3;
    }

    public class_2561 getChatComponent() {
        return this.ǵ;
    }

    public static void ѳ(Setting[] settingArray) {
        ŏ = settingArray;
    }

    public static Setting[] Ԕ() {
        return ŏ;
    }

    static {
        if (EventAddChat.Ԕ() != null) {
            EventAddChat.ѳ(new Setting[4]);
        }
    }
}

