/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_437
 */
package org.rusherhack.client.api.events.client.screen;

import net.minecraft.class_437;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventScreen$Change
extends EventCancellable {
    private class_437 χ;
    private final class_437 ë;

    public EventScreen$Change(class_437 class_4372, class_437 object) {
        EventScreen$Change eventScreen$Change = eventScreen$Change2;
        EventScreen$Change eventScreen$Change2 = object;
        object = eventScreen$Change;
        String string = EventScreen.Ϲ();
        Object object2 = object;
        object2.ë = class_4372;
        EventScreen$Change eventScreen$Change3 = eventScreen$Change2;
        ((EventScreen$Change)object2).χ = eventScreen$Change3;
        String string2 = string;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public class_437 getFrom() {
        return this.ë;
    }

    public class_437 getTo() {
        return this.χ;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public void setScreen(class_437 object) {
        EventScreen$Change eventScreen$Change = eventScreen$Change2;
        EventScreen$Change eventScreen$Change2 = object;
        object = eventScreen$Change;
        EventScreen$Change eventScreen$Change3 = eventScreen$Change2;
        ((EventScreen$Change)object).χ = eventScreen$Change3;
    }
}

