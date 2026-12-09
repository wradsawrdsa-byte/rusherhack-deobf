/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.event.stage.Stage;

public final class EventRender2D
extends EventRender {
    private final RenderContext ά;
    private final class_332 Զ;

    public RenderContext getRenderContext() {
        return this.ά;
    }

    public EventRender2D(class_332 class_3322, float f) {
        float f2 = f;
        EventRender2D eventRender2D = this;
        super(f2);
        eventRender2D.Զ = class_3322;
        EventRender2D eventRender2D2 = eventRender2D;
        eventRender2D.ά = new RenderContext(class_3322, f2);
    }

    public class_332 getGraphics() {
        RenderContext renderContext = this.ά;
        return RenderContext.graphics();
    }

    public Matrix3x2fStack getMatrixStack() {
        class_332 class_3322 = this.Զ;
        return class_332.method_51448();
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }
}

