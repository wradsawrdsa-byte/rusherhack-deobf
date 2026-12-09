/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.ui.window.view;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.ListView$ListItemView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;

public class ListView<T extends ListItemContent>
extends WindowView {
    public T selectedItem;
    public Consumer<T> deleteCallback;
    @Nullable
    public ListView$Column sortColumn;
    public final List<ListView$Column> columns;
    public final ListView$ListItemView itemView;
    public final List<T> items;
    public boolean sortAscending;

    public ListView(String string, Window iScrollable, List<T> list) {
        ListView listView = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = listView;
        boolean bl = WindowView.Ť();
        IScrollable iScrollable3 = iScrollable;
        IScrollable iScrollable4 = iScrollable;
        super(string, (Window)iScrollable2, new ArrayList());
        IScrollable iScrollable5 = iScrollable;
        ((ListView)iScrollable).columns = new ArrayList<ListView$Column>();
        Object var11_4 = null;
        ((ListView)iScrollable).sortColumn = var11_4;
        int n = 3 >> 1;
        ((ListView)iScrollable4).sortAscending = n;
        Object var13_6 = null;
        ((ListView)iScrollable4).selectedItem = var13_6;
        Object var14_7 = null;
        ((ListView)iScrollable3).deleteCallback = var14_7;
        ((ListView)iScrollable3).items = list;
        IScrollable iScrollable6 = iScrollable;
        ((ListView)iScrollable).itemView = new ListView$ListItemView((ListView)iScrollable6, (Window)iScrollable2, (ListView)iScrollable6, ((ListView)iScrollable6).items);
        WindowView.add(((ListView)iScrollable).itemView);
    }

    public List<ListView$Column> getColumns() {
        return this.columns;
    }

    public void setDeleteCallback(Consumer<T> object) {
        Object object2;
        ListView listView = object3;
        Object object3 = object;
        object = listView;
        ((ListView)object).deleteCallback = object2 = object3;
    }

    public ListView$Column addColumn(String object, Comparator<T> comparator, double d2) {
        ListView listView = object2;
        Object object2 = object;
        object = listView;
        Object object3 = object2 = new ListView$Column((ListView)object, (String)object2, comparator, d2);
        Object object4 = object3;
        List.add(object3);
        return ((ListView)object).columns;
    }

    @Nullable
    public T getSelectedItem() {
        return this.selectedItem;
    }

    public void resort() {
        boolean bl = WindowView.ɽ();
        ListView listView = comparator;
        if (listView.sortColumn == null) {
            return;
        }
        ListView listView2 = listView;
        ListView listView3 = listView2;
        Comparator comparator = ListView$Column.getComparator();
        if (((ListView)((Object)listView2.sortColumn)).sortAscending) {
            List<T> list = listView.items;
            List.sort(comparator);
            return;
        }
        List<T> list = listView.items;
        Object object = comparator;
        List.sort(Comparator.reversed());
    }

    public ListView$Column addColumn(String object) {
        ListView listView = object2;
        Object object2 = object;
        object = listView;
        Object object3 = object2 = new ListView$Column((ListView)object, (String)object2);
        Object object4 = object3;
        List.add(object3);
        return ((ListView)object).columns;
    }

    public void sortByColumn(ListView$Column iNamed) {
        boolean bl = WindowView.Ť();
        ListView listView = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = listView;
        if (((ListView)iNamed).sortColumn == iNamed2) {
            int n = !((ListView)iNamed).sortAscending ? 3 & 5 : 0;
            ((ListView)iNamed).sortAscending = n;
            v1 = iNamed;
        } else {
            v1 = iNamed;
            INamed iNamed3 = iNamed;
            INamed iNamed4 = iNamed2;
            ((ListView)iNamed3).sortColumn = iNamed4;
            int n = 4 ^ 5;
            ((ListView)iNamed3).sortAscending = n;
        }
        ListView.resort();
    }

    @Override
    public void renderViewContent(double d2, double d3) {
        ListView listView = this;
        WindowViewHandlerBase windowViewHandlerBase = WindowView.getViewHandler();
        double d4 = d3;
        double d5 = d2;
        WindowViewHandlerBase.handleRenderViewContent(this.itemView, d5, d4);
    }

    @Nullable
    public ListView$Column getSortColumn() {
        return this.sortColumn;
    }

    public double getColumnWidth(ListView$Column iNamed) {
        INamed iNamed2;
        ListView listView = iNamed2;
        iNamed2 = iNamed;
        iNamed = listView;
        double d2 = ((ListView$Column)iNamed2).Չ;
        INamed iNamed3 = iNamed;
        List<ListView$Column> list = ListView.getColumns();
        Stream stream = List.stream();
        reference v5 = Stream.mapToDouble(listView$Column -> listView$Column.Չ) / DoubleStream.sum();
        return (double)(iNamed * WindowView.getViewWidth());
    }

    public ListView$ListItemView getItemView() {
        return this.itemView;
    }

    public void setSelectedItem(ListItemContent windowContent) {
        ListView listView = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = listView;
        WindowContent windowContent3 = windowContent2;
        ((ListView)windowContent).selectedItem = windowContent3;
    }

    public ListView$Column addColumn(String object, double d2) {
        ListView listView = object2;
        Object object2 = object;
        object = listView;
        Object object3 = object2 = new ListView$Column((ListView)object, (String)object2, d2);
        Object object4 = object3;
        List.add(object3);
        return ((ListView)object).columns;
    }

    public boolean isSortAscending() {
        return this.sortAscending;
    }
}

