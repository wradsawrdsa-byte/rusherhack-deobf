/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.interfaces;

import org.rusherhack.core.interfaces.IClickable;

public interface IDraggable
extends IClickable {
    public void mouseMoved(double var1, double var3);

    default public boolean isDragging() {
        return (3 >> 2) != 0;
    }
}

