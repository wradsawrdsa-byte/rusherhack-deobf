/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.impl.Ⱦ;

public final class Ī
extends ResizeableHudElement {
    @Override
    public double getHeight() {
        return 64.0;
    }

    public Ī() {
        super(ż_0.ġ("U0t<}<i2'b&s"));
    }

    @Override
    public void renderContent(RenderContext object, double d2, double d3) {
        Ī ī = object2;
        Object object2 = object;
        object = ī;
        object2 = Ⱦ.π;
        Object object3 = object;
        IRenderer2D iRenderer2D = IRenderable2D.getRenderer();
        double d4 = 64.0;
        double d5 = 64.0;
        double d6 = 0.0;
        double d7 = 0.0;
        IRenderer2D.drawGraphicRectangle((IGraphic)object2, d7, d6, d5, d4);
    }

    @Override
    public double getWidth() {
        return 64.0;
    }

    private static String e(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

