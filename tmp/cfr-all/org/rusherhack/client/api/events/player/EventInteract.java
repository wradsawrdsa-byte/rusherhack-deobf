/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_3966
 */
package org.rusherhack.client.api.events.player;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_3966;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventInteract
extends EventCancellable {
    private final class_1297 վ;
    private final class_1268 ƞ;
    private boolean U;
    private final class_3966 Ũ;
    private final EventInteract$Action Ͼ;

    public class_3966 getHitResult() {
        return this.Ũ;
    }

    public boolean isUsingSecondaryAction() {
        return this.U;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public void setUsingSecondaryAction(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        EventInteract eventInteract = this;
        eventInteract.U = bl2 = bl3;
    }

    public EventInteract$Action getAction() {
        return this.Ͼ;
    }

    public EventInteract(class_1297 class_12972, class_1268 class_12682, boolean bl, EventInteract$Action eventInteract$Action, class_3966 object) {
        boolean bl2;
        EventInteract eventInteract = eventInteract2;
        EventInteract eventInteract2 = object;
        object = eventInteract;
        String string = EventMove.Ý();
        Object object2 = object;
        Object object3 = object;
        object.վ = class_12972;
        object3.ƞ = class_12682;
        ((EventInteract)object3).U = bl2 = bl;
        object2.Ͼ = eventInteract$Action;
        object2.Ũ = eventInteract2;
        String string2 = string;
    }

    public class_1297 getTargetEntity() {
        return this.վ;
    }

    public class_1268 getHand() {
        return this.ƞ;
    }
}

