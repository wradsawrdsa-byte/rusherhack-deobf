/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11659
 *  net.minecraft.class_1297
 *  net.minecraft.class_2561
 *  net.minecraft.class_4587
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_4587;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity$Nametag
extends EventCancellable {
    private class_2561 Ŗ;
    private final class_11659 t;
    private final int Ҝ;
    private final class_1297 ƥ;
    private final class_4587 і;

    public class_2561 getDisplayName() {
        return this.Ŗ;
    }

    public EventRenderEntity$Nametag(class_1297 class_12972, class_2561 class_25612, class_4587 class_45872, class_11659 class_116592, int n) {
        class_2561 class_25613;
        EventRenderEntity$Nametag eventRenderEntity$Nametag;
        int n2 = n;
        EventRenderEntity$Nametag eventRenderEntity$Nametag2 = eventRenderEntity$Nametag = this;
        EventRenderEntity$Nametag eventRenderEntity$Nametag3 = eventRenderEntity$Nametag;
        eventRenderEntity$Nametag.ƥ = class_12972;
        eventRenderEntity$Nametag3.Ŗ = class_25613 = class_25612;
        eventRenderEntity$Nametag3.і = class_45872;
        eventRenderEntity$Nametag2.t = class_116592;
        eventRenderEntity$Nametag2.Ҝ = n2;
    }

    public class_11659 getNodeCollector() {
        return this.t;
    }

    public void setDisplayName(class_2561 object) {
        EventRenderEntity$Nametag eventRenderEntity$Nametag = eventRenderEntity$Nametag2;
        EventRenderEntity$Nametag eventRenderEntity$Nametag2 = object;
        object = eventRenderEntity$Nametag;
        EventRenderEntity$Nametag eventRenderEntity$Nametag3 = eventRenderEntity$Nametag2;
        ((EventRenderEntity$Nametag)object).Ŗ = eventRenderEntity$Nametag3;
    }

    public class_4587 getMatrixStack() {
        return this.і;
    }

    public class_1297 getEntity() {
        return this.ƥ;
    }

    public int getPackedLight() {
        return this.Ҝ;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }
}

