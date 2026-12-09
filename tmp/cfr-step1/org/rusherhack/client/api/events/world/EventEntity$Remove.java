/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_5529
 */
package org.rusherhack.client.api.events.world;

import net.minecraft.class_1297;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.core.event.stage.Stage;

public final class EventEntity$Remove
extends EventEntity {
    private final class_1297.class_5529 ʌ;

    public class_1297.class_5529 getReason() {
        return this.ʌ;
    }

    public EventEntity$Remove(class_1297 class_12972, class_1297.class_5529 object) {
        EventEntity$Remove eventEntity$Remove = eventEntity$Remove2;
        EventEntity$Remove eventEntity$Remove2 = object;
        object = eventEntity$Remove;
        int[] nArray = EventEntity.Ж();
        super(class_12972);
        object.ʌ = eventEntity$Remove2;
        int[] nArray2 = nArray;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }
}

