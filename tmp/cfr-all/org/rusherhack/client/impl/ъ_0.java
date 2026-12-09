/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.ó_0;
import org.rusherhack.client.impl.ҿ_0;

/*
 * Renamed from org.rusherhack.client.impl.ъ
 */
public abstract class ъ_0
extends ó_0 {
    @Override
    public double getWidth() {
        ъ_0 ъ_02 = this;
        IFontRenderer iFontRenderer = ó_0.getFontRenderer();
        ъ_0 ъ_03 = this;
        return IFontRenderer.getStringWidth(ъ_0.ɤ()) + 4.0;
    }

    @Override
    public void render(RenderContext object, double d2, double d3) {
        ъ_0 ъ_02 = object2;
        Object object2 = object;
        Object object3 = object = ъ_02;
        IFontRenderer iFontRenderer = ó_0.getFontRenderer();
        Object object4 = object;
        int n = -1;
        double d4 = 1.5;
        double d5 = 2.0;
        IFontRenderer.drawString(ъ_0.ɤ(), d5, d4, n);
    }

    @Override
    public double getHeight() {
        ъ_0 ъ_02 = this;
        IFontRenderer iFontRenderer = ó_0.getFontRenderer();
        return IFontRenderer.getFontHeight() + 2.0;
    }

    public ъ_0(ҿ_0 elementBase) {
        ъ_0 ъ_02 = elementBase2;
        ElementBase elementBase2 = elementBase;
        elementBase = ъ_02;
        super((ҿ_0)elementBase2);
    }

    public abstract String ɤ();
}

