/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_243
 */
package org.rusherhack.client.api.events.player;

import net.minecraft.class_1297;
import net.minecraft.class_243;
import org.rusherhack.client.api.events.player.EventMove;

public final class EventMove$Mount
extends EventMove {
    private final class_1297 ŉ;

    public EventMove$Mount(class_1297 class_12972, class_243 object) {
        EventMove$Mount eventMove$Mount = eventMove$Mount2;
        EventMove$Mount eventMove$Mount2 = object;
        object = eventMove$Mount;
        super((class_243)eventMove$Mount2);
        object.ŉ = class_12972;
    }

    public class_1297 getEntity() {
        return this.ŉ;
    }
}

