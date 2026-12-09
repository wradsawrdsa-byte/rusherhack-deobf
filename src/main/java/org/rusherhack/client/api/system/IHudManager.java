/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import java.awt.Color;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.core.feature.IFeatureManager;

public interface IHudManager
extends IFeatureManager<HudElement> {
    public Color getSecondaryColor();

    public void moveToTop(HudElement var1);

    public Color getModuleToggleColor(boolean var1);

    public Color getPrimaryColor();

    public double getScale();

    public Color getBackgroundColor();

    public boolean isGlobalColorSynced();

    public boolean isThemeColorSynced();
}

