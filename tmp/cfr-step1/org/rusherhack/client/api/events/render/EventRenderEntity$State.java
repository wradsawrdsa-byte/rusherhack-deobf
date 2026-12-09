/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10017
 *  net.minecraft.class_1297
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_10017;
import net.minecraft.class_1297;
import org.rusherhack.core.event.type.Event;

public final class EventRenderEntity$State
extends Event {
    public final class_10017 renderState;
    public final float partialTicks;
    public final class_1297 entity;

    public class_10017 getRenderState() {
        return this.renderState;
    }

    public float getPartialTicks() {
        return this.partialTicks;
    }

    public EventRenderEntity$State(class_1297 class_12972, class_10017 class_100172, float f) {
        EventRenderEntity$State eventRenderEntity$State;
        float f2 = f;
        EventRenderEntity$State eventRenderEntity$State2 = eventRenderEntity$State = this;
        eventRenderEntity$State.entity = class_12972;
        eventRenderEntity$State2.renderState = class_100172;
        eventRenderEntity$State2.partialTicks = f2;
    }

    public class_1297 getEntity() {
        return this.entity;
    }
}

