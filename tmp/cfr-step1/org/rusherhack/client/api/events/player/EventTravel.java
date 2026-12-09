/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_241
 */
package org.rusherhack.client.api.events.player;

import net.minecraft.class_241;
import org.rusherhack.client.api.events.player.EventTravel$Action;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventTravel
extends Event {
    private float ʆ;
    private float Ŵ;
    private final EventTravel$Action g;

    public class_241 getRotationVector() {
        EventTravel eventTravel = this;
        return new class_241(eventTravel.ʆ, eventTravel.Ŵ);
    }

    public float getYaw() {
        return this.Ŵ;
    }

    public EventTravel(class_241 class_2412, EventTravel$Action object) {
        float f;
        float f2;
        EventTravel eventTravel = object2;
        Object object2 = object;
        Object object3 = object = eventTravel;
        class_241 class_2413 = class_2412;
        ((EventTravel)object).Ŵ = f2 = class_2413.field_1342;
        ((EventTravel)object3).ʆ = f = class_2413.field_1343;
        ((EventTravel)object3).g = object2;
    }

    public EventTravel$Action getAction() {
        return this.g;
    }

    public void setYaw(float f) {
        float f2;
        float f3 = f;
        EventTravel eventTravel = this;
        eventTravel.Ŵ = f2 = f3;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public void setPitch(float f) {
        float f2;
        float f3 = f;
        EventTravel eventTravel = this;
        eventTravel.ʆ = f2 = f3;
    }

    public float getPitch() {
        return this.ʆ;
    }
}

