/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.panel;

import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;

public abstract class PanelItemBase<T extends IPanelItem>
implements IPanelItem {
    public final T parent;
    public final List<T> subItems;
    public final PanelBase<?> panel;
    private static int f;

    public PanelBase<?> getPanel() {
        return this.panel;
    }

    public PanelItemBase(PanelBase<?> panelBase, T object) {
        PanelItemBase panelItemBase = panelItemBase2;
        PanelItemBase<T> panelItemBase2 = object;
        Object object2 = object = panelItemBase;
        Object object3 = object;
        ((PanelItemBase)object3).subItems = new ArrayList<T>();
        ((PanelItemBase)object2).panel = panelBase;
        ((PanelItemBase)object2).parent = panelItemBase2;
    }

    public List<T> getSubItemList() {
        return this.subItems;
    }

    public void addSubItem(T object) {
        PanelItemBase panelItemBase = panelItemBase2;
        PanelItemBase<T> panelItemBase2 = object;
        object = panelItemBase;
        List<T> list = ((PanelItemBase)object).subItems;
        List.add(panelItemBase2);
    }

    public T getParent() {
        return this.parent;
    }

    public static void Ɔ(int n) {
        f = n;
    }

    public static int ʘ() {
        return f;
    }

    public static int ϯ() {
        int n = PanelItemBase.ʘ();
        return 0;
    }

    static {
        if (PanelItemBase.ʘ() == 0) {
            PanelItemBase.Ɔ(26);
        }
    }
}

