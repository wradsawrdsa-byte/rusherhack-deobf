/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.Event;

public final class EventRenderEntity$Nametag$Check
extends Event {
    private final class_1297 Ɩ;
    private boolean ğ;

    public boolean shouldShowName() {
        return this.ğ;
    }

    public EventRenderEntity$Nametag$Check(class_1297 class_12972, boolean bl) {
        boolean bl2;
        EventRenderEntity$Nametag$Check eventRenderEntity$Nametag$Check;
        boolean bl3 = bl;
        EventRenderEntity$Nametag$Check eventRenderEntity$Nametag$Check2 = eventRenderEntity$Nametag$Check = this;
        eventRenderEntity$Nametag$Check2.Ɩ = class_12972;
        eventRenderEntity$Nametag$Check2.ğ = bl2 = bl3;
    }

    public class_1297 getEntity() {
        return this.Ɩ;
    }

    public void setShouldShowName(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        EventRenderEntity$Nametag$Check eventRenderEntity$Nametag$Check = this;
        eventRenderEntity$Nametag$Check.ğ = bl2 = bl3;
    }
}

