/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import org.rusherhack.client.api.render.font.IFontRenderer;

public interface Fonts {
    public IFontRenderer getClickGuiFontRenderer();

    public IFontRenderer getVanillaFontRenderer();

    public IFontRenderer getWindowFontRenderer();

    public IFontRenderer getFontRenderer();

    public IFontRenderer getHudFontRenderer();

    public IFontRenderer getCustomFontRenderer();
}

