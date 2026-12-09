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

public final class EventScreen$Initialize
extends EventScreen {
    @Override
    public Stage getStage() {
        return super.getStage();
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }

    public EventScreen$Initialize(class_437 object) {
        EventScreen$Initialize eventScreen$Initialize = eventScreen$Initialize2;
        EventScreen$Initialize eventScreen$Initialize2 = object;
        object = eventScreen$Initialize;
        super((class_437)eventScreen$Initialize2);
    }
}

