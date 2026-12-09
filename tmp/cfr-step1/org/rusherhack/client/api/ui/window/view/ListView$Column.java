/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

import java.util.Comparator;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.core.interfaces.INamed;

public final class ListView$Column
implements INamed {
    private final String ԏ;
    public final double Չ;
    private Comparator Զ;

    public ListView$Column(ListView listView, String object2, double d2) {
        ListView$Column listView$Column = object3;
        Object object3 = object2;
        Object object4 = object2 = listView$Column;
        Object object5 = object4;
        ((ListView$Column)object4)(listView, (String)object3, null, d2);
        ListView$Column.setComparator(Comparator.comparing(object -> {
            ListView$Column listView$Column = object2;
            Object object2 = object;
            object = listView$Column;
            Object object3 = object2;
            return ListItemContent.getAsString((ListView$Column)object);
        }));
    }

    public ListView$Column(ListView listView, String object) {
        ListView$Column listView$Column = object2;
        Object object2 = object;
        object = listView$Column;
        ((ListView$Column)object)(listView, (String)object2, 1.0);
    }

    public ListView$Column(ListView listView, String string, Comparator object, double d2) {
        Object object2;
        ListView$Column listView$Column = object3;
        Object object3 = object;
        Object object4 = object = listView$Column;
        object();
        ((ListView$Column)object).ԏ = string;
        ((ListView$Column)object4).Զ = object2 = object3;
        ((ListView$Column)object4).Չ = d2;
    }

    public void setComparator(Comparator object) {
        Object object2;
        ListView$Column listView$Column = object3;
        Object object3 = object;
        object = listView$Column;
        ((ListView$Column)object).Զ = object2 = object3;
    }

    @Override
    public String getName() {
        return this.ԏ;
    }

    public Comparator getComparator() {
        return this.Զ;
    }
}

