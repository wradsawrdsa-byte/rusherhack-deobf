/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.interfaces;

import org.rusherhack.core.interfaces.IHoverable;

public interface IClickable
extends IHoverable {
    public boolean mouseClicked(double var1, double var3, int var5);

    default public void mouseReleased(double d2, double d3, int n) {
        int n2 = n;
        IClickable iClickable = this;
    }
}

