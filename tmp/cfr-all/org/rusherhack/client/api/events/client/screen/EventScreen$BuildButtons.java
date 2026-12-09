/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_4068
 *  net.minecraft.class_437
 */
package org.rusherhack.client.api.events.client.screen;

import java.util.List;
import net.minecraft.class_4068;
import net.minecraft.class_437;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.core.event.stage.Stage;

public final class EventScreen$BuildButtons
extends EventScreen {
    private final List<class_4068> X;

    public EventScreen$BuildButtons(class_437 class_4372, List<class_4068> object) {
        EventScreen$BuildButtons eventScreen$BuildButtons = object2;
        Object object2 = object;
        object = eventScreen$BuildButtons;
        ((EventScreen)object)(class_4372);
        ((EventScreen$BuildButtons)object).X = object2;
        String string = EventScreen.Ϲ();
    }

    public List<class_4068> getElements() {
        return this.X;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }
}

