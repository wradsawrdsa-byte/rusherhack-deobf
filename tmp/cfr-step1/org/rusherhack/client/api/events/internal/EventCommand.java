/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.events.internal;

import net.minecraft.class_2561;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.internal.EventRusherHack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventCommand
extends Event {
    private class_2561 Ֆ;
    private final String ά;

    @Nullable
    public class_2561 getOutputAsComponent() {
        return this.Ֆ;
    }

    public void setOutput(class_2561 object) {
        EventCommand eventCommand = eventCommand2;
        EventCommand eventCommand2 = object;
        object = eventCommand;
        EventCommand eventCommand3 = eventCommand2;
        ((EventCommand)object).Ֆ = eventCommand3;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public String getInput() {
        return this.ά;
    }

    @Deprecated
    @Nullable
    public String getOutput() {
        String[] stringArray = EventRusherHack.Ѥ();
        if (this.Ֆ == null) {
            return null;
        }
        class_2561 class_25612 = this.Ֆ;
        return class_2561.getString();
    }

    public EventCommand(String object) {
        EventCommand eventCommand = object2;
        Object object2 = object;
        Object object3 = object = eventCommand;
        ((Event)object)();
        Object var9_2 = null;
        ((EventCommand)object3).Ֆ = var9_2;
        ((EventCommand)object3).ά = object2;
        String[] stringArray = EventRusherHack.Ѥ();
    }
}

