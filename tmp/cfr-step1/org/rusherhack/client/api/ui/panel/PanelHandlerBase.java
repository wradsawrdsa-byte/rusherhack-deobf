/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.panel;

import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;

public abstract class PanelHandlerBase<T extends ElementBase>
extends ElementHandlerBase<T> {
    public final List<T> panels;

    public abstract T createPanel(String var1);

    @Override
    public List<T> getElements() {
        return this.panels;
    }

    public void addPanel(T object) {
        PanelHandlerBase panelHandlerBase = panelHandlerBase2;
        PanelHandlerBase<T> panelHandlerBase2 = object;
        object = panelHandlerBase;
        List<T> list = ((PanelHandlerBase)object).panels;
        List.add(panelHandlerBase2);
    }

    public PanelHandlerBase(boolean bl) {
        boolean bl2 = bl;
        PanelHandlerBase panelHandlerBase = this;
        super(bl2);
        PanelHandlerBase panelHandlerBase2 = panelHandlerBase;
        panelHandlerBase2.panels = new ArrayList<T>();
    }

    @Override
    public IFontRenderer getFontRenderer() {
        Fonts fonts = RusherHackAPI.fonts();
        return Fonts.getClickGuiFontRenderer();
    }

    @Override
    public void moveElementToTop(T object) {
        PanelHandlerBase panelHandlerBase = panelHandlerBase2;
        PanelHandlerBase<T> panelHandlerBase2 = object;
        object = panelHandlerBase;
        List<T> list = ((PanelHandlerBase)object).panels;
        boolean bl = List.remove(panelHandlerBase2);
        List<T> cfr_ignored_0 = ((PanelHandlerBase)object).panels;
        List.add(panelHandlerBase2);
    }
}

