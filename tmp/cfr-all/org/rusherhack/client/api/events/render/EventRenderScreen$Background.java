/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderScreen$Background
extends EventCancellable {
    private final class_332 ҟ;
    private final class_437 Ȱ;

    public EventRenderScreen$Background(class_437 class_4372, class_332 object) {
        EventRenderScreen$Background eventRenderScreen$Background = eventRenderScreen$Background2;
        EventRenderScreen$Background eventRenderScreen$Background2 = object;
        Object object2 = object = eventRenderScreen$Background;
        object2.Ȱ = class_4372;
        object2.ҟ = eventRenderScreen$Background2;
    }

    public class_332 getGraphics() {
        return this.ҟ;
    }

    public class_437 getScreen() {
        return this.Ȱ;
    }
}

