/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2248
 *  net.minecraft.class_243
 */
package org.rusherhack.client.api.events.player;

import net.minecraft.class_2248;
import net.minecraft.class_243;
import org.rusherhack.client.api.events.player.EventMove;

public final class EventMove$FallOnBlock
extends EventMove {
    private final class_2248 Δ;

    public class_2248 getBlock() {
        return this.Δ;
    }

    public EventMove$FallOnBlock(class_2248 class_22482, class_243 object) {
        EventMove$FallOnBlock eventMove$FallOnBlock = eventMove$FallOnBlock2;
        EventMove$FallOnBlock eventMove$FallOnBlock2 = object;
        object = eventMove$FallOnBlock;
        super((class_243)eventMove$FallOnBlock2);
        object.Δ = class_22482;
    }
}

