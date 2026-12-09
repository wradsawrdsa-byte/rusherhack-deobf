/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package org.rusherhack.client.api.events.world;

import net.minecraft.class_1297;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.core.event.stage.Stage;

public final class EventEntity$Add
extends EventEntity {
    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public EventEntity$Add(class_1297 object) {
        EventEntity$Add eventEntity$Add = eventEntity$Add2;
        EventEntity$Add eventEntity$Add2 = object;
        object = eventEntity$Add;
        super((class_1297)eventEntity$Add2);
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }
}

