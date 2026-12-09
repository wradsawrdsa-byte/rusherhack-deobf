/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.api.ui.theme.ThemeBase;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.Մ;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;

public abstract class Ȣ
extends ŝ_0 {
    public final Timer ό;
    public int Ƈ;

    public Ȣ(PanelBase<?> panelBase, ŝ_0 ŝ_02) {
        int n;
        Ȣ ȣ = ŝ_03;
        ŝ_0 ŝ_03 = ŝ_02;
        ŝ_02 = ȣ;
        ŝ_02(panelBase, ŝ_03);
        ((Ȣ)ŝ_02).Ƈ = n = 2 & 5;
        ŝ_0 ŝ_04 = ŝ_02;
        ((Ȣ)ŝ_02).ό = new Timer();
    }

    public Color ď(boolean bl) {
        Ȣ ȣ = color;
        Մ մ2 = Մ.Ւ;
        Color color = ThemeBase.getPrimaryColor();
        if (bl) {
            Color color2 = color;
            return Color.darker();
        }
        return color;
    }

    public int ԏ(double d2, double d3) {
        Ȣ ȣ;
        Ȣ ȣ2 = ȣ = this;
        Ȣ ȣ3 = ȣ2;
        Ȣ ȣ4 = ȣ2;
        Ȣ ȣ5 = ȣ2;
        int n = Color.getRGB();
        return ColorUtils.interpolateColor(((Ȣ)((Object)Ȣ.ď((boolean)ŝ_0.ͷ((double)d2, (double)d3)))).Ƈ, n, 0.3f);
    }

    @Override
    public void render(RenderContext object, double d2, double d3) {
        Ȣ ȣ = object2;
        Object object2 = object;
        Object object3 = object = ȣ;
        Object object4 = object3;
        super.render((RenderContext)object2, d2, d3);
        Ȣ.Π(d2, d3);
    }

    public void Π(double d2, double d3) {
        Ȣ ȣ = this;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        IFontRenderer iFontRenderer = PanelBase.getFontRenderer();
        Ȣ ȣ2 = this;
        int n = -1;
        double d4 = 2.0;
        double d5 = 2.0;
        IFontRenderer.drawString(Ȣ.Қ(), d5, d4, n);
    }

    public abstract String Қ();
}

