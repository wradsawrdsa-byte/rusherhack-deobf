/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10017
 *  net.minecraft.class_11659
 *  net.minecraft.class_1297
 *  net.minecraft.class_4587
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity
extends EventCancellable {
    private final double Ϣ;
    private final float Ŏ;
    private final class_4587 Ҟ;
    private final float ƽ;
    private final class_1297 ӏ;
    private final double ɹ;
    private final double η;
    private final class_10017 ʧ;
    private class_11659 ϡ;
    private final int Ǳ;
    private boolean o;

    public float getRotationYaw() {
        return this.Ŏ;
    }

    public double getZ() {
        return this.ɹ;
    }

    public double getX() {
        return this.Ϣ;
    }

    public class_4587 getMatrixStack() {
        return this.Ҟ;
    }

    public double getY() {
        return this.η;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public void setNodeCollector(class_11659 object) {
        EventRenderEntity eventRenderEntity = eventRenderEntity2;
        EventRenderEntity eventRenderEntity2 = object;
        object = eventRenderEntity;
        EventRenderEntity eventRenderEntity3 = eventRenderEntity2;
        ((EventRenderEntity)object).ϡ = eventRenderEntity3;
    }

    public int getPackedLight() {
        return this.Ǳ;
    }

    public class_10017 getRenderState() {
        return this.ʧ;
    }

    public void setRenderModel(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        EventRenderEntity eventRenderEntity = this;
        eventRenderEntity.o = bl2 = bl3;
    }

    public EventRenderEntity(class_1297 class_12972, class_10017 class_100172, double d2, double d3, double d4, float f, float f2, class_4587 class_45872, class_11659 class_116592, int n) {
        class_11659 class_116593;
        int n2 = n;
        EventRenderEntity eventRenderEntity = this;
        int[] nArray = EventRender.Ѿ();
        EventRenderEntity eventRenderEntity2 = eventRenderEntity;
        EventRenderEntity eventRenderEntity3 = eventRenderEntity;
        EventRenderEntity eventRenderEntity4 = eventRenderEntity;
        EventRenderEntity eventRenderEntity5 = eventRenderEntity;
        EventRenderEntity eventRenderEntity6 = eventRenderEntity;
        int n3 = 3 & 5;
        eventRenderEntity.o = n3;
        eventRenderEntity6.ӏ = class_12972;
        eventRenderEntity6.ʧ = class_100172;
        eventRenderEntity5.Ϣ = d2;
        eventRenderEntity5.η = d3;
        eventRenderEntity4.ɹ = d4;
        eventRenderEntity4.Ŏ = f;
        eventRenderEntity3.ƽ = f2;
        eventRenderEntity3.Ҟ = class_45872;
        eventRenderEntity2.ϡ = class_116593 = class_116592;
        eventRenderEntity2.Ǳ = n2;
        int[] nArray2 = nArray;
    }

    public class_11659 getNodeCollector() {
        return this.ϡ;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public boolean shouldRenderModel() {
        return this.o;
    }

    public class_1297 getEntity() {
        return this.ӏ;
    }

    public float getPartialTicks() {
        return this.ƽ;
    }
}

