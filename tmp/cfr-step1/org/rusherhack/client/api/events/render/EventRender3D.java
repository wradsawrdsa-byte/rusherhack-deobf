/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1937
 *  net.minecraft.class_4587
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_1937;
import net.minecraft.class_4587;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.render.IRenderer3D;

public final class EventRender3D
extends EventRender {
    private final IRenderer3D ց;
    private final class_4587 Ǡ;

    public EventRender3D(IRenderer3D iRenderer3D, class_4587 class_45872, float f) {
        EventRender3D eventRender3D;
        float f2 = f;
        EventRender3D eventRender3D2 = eventRender3D = this;
        super(f2);
        eventRender3D2.ց = iRenderer3D;
        eventRender3D2.Ǡ = class_45872;
    }

    public IRenderer3D getRenderer() {
        return this.ց;
    }

    public class_1937 getLevel() {
        return Globals.mc.field_1687;
    }

    public class_4587 getMatrixStack() {
        return this.Ǡ;
    }
}

