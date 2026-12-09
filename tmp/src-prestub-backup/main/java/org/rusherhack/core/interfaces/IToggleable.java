/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.interfaces;

public interface IToggleable {
    public void toggle();

    public void onEnable();

    public void onDisable();

    public void setToggled(boolean var1);

    public boolean isToggled();
}

