/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_2818
 */
package org.rusherhack.client.api.events.world;

import net.minecraft.class_1923;
import net.minecraft.class_2818;
import org.rusherhack.client.api.events.world.EventChunk;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.core.event.stage.Stage;

public final class EventChunk$Load
extends EventChunk {
    private final class_2818 r;

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public class_2818 getChunk() {
        return this.r;
    }

    public EventChunk$Load(class_1923 class_19232, class_2818 object) {
        EventChunk$Load eventChunk$Load = eventChunk$Load2;
        EventChunk$Load eventChunk$Load2 = object;
        object = eventChunk$Load;
        int[] nArray = EventEntity.Ж();
        super(class_19232);
        object.r = eventChunk$Load2;
        int[] nArray2 = nArray;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }
}

