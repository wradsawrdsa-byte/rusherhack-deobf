/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.type;

import org.rusherhack.core.event.stage.IStageable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;

public abstract class Event
implements IStageable {
    private Stage ɴ;
    private static Setting[] џ;

    public void setStage(Stage object) {
        Event event = object2;
        Object object2 = object;
        object = event;
        Object object3 = object2;
        ((Event)object).ɴ = object3;
    }

    public Event(Stage object) {
        Event event = object2;
        Object object2 = object;
        object = event;
        Object object3 = object2;
        ((Event)object).ɴ = object3;
    }

    public Stage getPreferredStage() {
        return Stage.ON;
    }

    @Override
    public Stage getStage() {
        return this.ɴ;
    }

    public Event() {
        Stage stage;
        this.ɴ = stage = Stage.ON;
    }

    public static void Օ(Setting[] settingArray) {
        џ = settingArray;
    }

    public static Setting[] Ɂ() {
        return џ;
    }

    static {
        if (Event.Ɂ() == null) {
            Event.Օ(new Setting[2]);
        }
    }
}

