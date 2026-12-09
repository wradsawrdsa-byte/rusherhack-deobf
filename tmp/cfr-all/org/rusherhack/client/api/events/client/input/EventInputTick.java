/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventInputTick
extends Event {
    private final PlayerInput$Builder ƍ;

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }

    public EventInputTick(PlayerInput$Builder object) {
        EventInputTick eventInputTick = object2;
        Object object2 = object;
        object = eventInputTick;
        ((Event)object)();
        ((EventInputTick)object).ƍ = object2;
    }

    public PlayerInput$Builder getInput() {
        return this.ƍ;
    }
}

