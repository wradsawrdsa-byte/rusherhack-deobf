/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.ԕ_0;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IClickable;

/*
 * Renamed from org.rusherhack.client.impl.t
 */
public final class t_0
extends ԕ_0 {
    public t_0(PanelBase<?> panelBase, HudElement iClickable) {
        t_0 t_02 = iClickable2;
        IClickable iClickable2 = iClickable;
        iClickable = t_02;
        super(panelBase, (IFeature)((Object)iClickable2));
    }
}

