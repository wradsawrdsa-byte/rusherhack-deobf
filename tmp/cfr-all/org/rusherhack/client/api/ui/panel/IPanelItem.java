/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.panel;

import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITypeable;

public interface IPanelItem
extends IRenderable2D,
IClickable,
ITypeable {
    public double getWidth();

    public double getHeight(boolean var1);

    public boolean isHovered(double var1, double var3, boolean var5);

    @Override
    default public boolean isHovered(double d2, double d3) {
        IPanelItem iPanelItem = this;
        return IPanelItem.isHovered(d2, d3, (3 & 5) != 0);
    }

    default public boolean isVisible() {
        return (2 ^ 3) != 0;
    }
}

