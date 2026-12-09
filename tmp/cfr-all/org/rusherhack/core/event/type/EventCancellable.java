/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.type;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public class EventCancellable
extends Event {
    private boolean ȼ;

    public void setCancelled(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        EventCancellable eventCancellable = this;
        eventCancellable.ȼ = bl2 = bl3;
    }

    public EventCancellable() {
        Setting[] settingArray = Event.Ɂ();
        int n = 2 & 5;
        this.ȼ = n;
        Setting[] settingArray2 = settingArray;
    }

    public boolean isCancelled() {
        return this.ȼ;
    }

    public EventCancellable(Stage object) {
        EventCancellable eventCancellable = object2;
        Object object2 = object;
        object = eventCancellable;
        Setting[] settingArray = Event.Ɂ();
        super((Stage)((Object)object2));
        int n = 3 & 4;
        ((EventCancellable)object).ȼ = n;
        Setting[] settingArray2 = settingArray;
    }
}

