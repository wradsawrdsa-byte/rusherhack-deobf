/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.serialize.JsonSerializable;

public interface IHudElement
extends IFeatureConfigurable,
IRenderable2D,
IToggleable,
ITickable,
IDraggable,
JsonSerializable {
    default public boolean shouldDrawBackground() {
        return (3 & 5) != 0;
    }

    @Deprecated(forRemoval=true)
    default public void renderContent(RenderContext renderContext, int n, int n2) {
        IHudElement iHudElement;
        int n3 = n2;
        IHudElement iHudElement2 = iHudElement = this;
        double d2 = n3;
        double d3 = n;
        IHudElement.renderContent(renderContext, d3, d2);
    }

    default public void renderContent(RenderContext object, double d2, double d3) {
        IHudElement iHudElement = object2;
        Object object2 = object;
        Object object3 = object = iHudElement;
        int n = (int)d3;
        int n2 = (int)d2;
        IHudElement.renderContent((RenderContext)object2, n2, n);
    }
}

