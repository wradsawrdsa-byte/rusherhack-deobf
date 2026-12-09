/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render;

import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;

public interface IRenderable2D {
    public void render(RenderContext var1, double var2, double var4);

    default public void render(RenderContext object) {
        IRenderable2D iRenderable2D = object2;
        Object object2 = object;
        Object object3 = object = iRenderable2D;
        double d2 = -1.0;
        double d3 = -1.0;
        IRenderable2D.render((RenderContext)object2, d3, d2);
    }

    default public IRenderer2D getRenderer() {
        return RusherHackAPI.getRenderer2D();
    }

    default public IFontRenderer getFontRenderer() {
        Fonts fonts = RusherHackAPI.fonts();
        return Fonts.getFontRenderer();
    }
}

