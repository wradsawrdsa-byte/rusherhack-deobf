/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11659
 *  net.minecraft.class_11954
 *  net.minecraft.class_2586
 *  net.minecraft.class_4587
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_11659;
import net.minecraft.class_11954;
import net.minecraft.class_2586;
import net.minecraft.class_4587;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderBlockEntity
extends EventCancellable {
    private final boolean ü;
    private final float ѯ;
    private class_11659 ŧ;
    private final int ɫ;
    private final class_11954 є;
    private final class_4587 ì;
    private final class_2586 Ņ;

    public int getPackedLight() {
        return this.ɫ;
    }

    public boolean isWorldRender() {
        return this.ü;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public void setNodeCollector(class_11659 object) {
        EventRenderBlockEntity eventRenderBlockEntity = eventRenderBlockEntity2;
        EventRenderBlockEntity eventRenderBlockEntity2 = object;
        object = eventRenderBlockEntity;
        EventRenderBlockEntity eventRenderBlockEntity3 = eventRenderBlockEntity2;
        ((EventRenderBlockEntity)object).ŧ = eventRenderBlockEntity3;
    }

    public class_11954 getRenderState() {
        return this.є;
    }

    public class_2586 getBlockEntity() {
        return this.Ņ;
    }

    public class_11659 getNodeCollector() {
        return this.ŧ;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public class_4587 getPoseStack() {
        return this.ì;
    }

    public float getPartialTicks() {
        return this.ѯ;
    }

    public EventRenderBlockEntity(class_2586 class_25862, class_11954 class_119542, float f, class_4587 class_45872, class_11659 class_116592, int n, boolean bl) {
        class_11659 class_116593;
        boolean bl2 = bl;
        EventRenderBlockEntity eventRenderBlockEntity = this;
        int[] nArray = EventRender.Ѿ();
        EventRenderBlockEntity eventRenderBlockEntity2 = eventRenderBlockEntity;
        EventRenderBlockEntity eventRenderBlockEntity3 = eventRenderBlockEntity;
        EventRenderBlockEntity eventRenderBlockEntity4 = eventRenderBlockEntity;
        eventRenderBlockEntity.Ņ = class_25862;
        eventRenderBlockEntity4.є = class_119542;
        eventRenderBlockEntity4.ѯ = f;
        eventRenderBlockEntity3.ì = class_45872;
        eventRenderBlockEntity3.ŧ = class_116593 = class_116592;
        eventRenderBlockEntity2.ɫ = n;
        eventRenderBlockEntity2.ü = bl2;
        int[] nArray2 = nArray;
    }
}

