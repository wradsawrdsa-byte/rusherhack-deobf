/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.bind.key;

public interface IKey {
    default public String getDisplayLabel() {
        IKey iKey = this;
        return IKey.getLabel(5 >> 2);
    }

    public String getLabel(boolean var1);

    public boolean isKeyDown();
}

