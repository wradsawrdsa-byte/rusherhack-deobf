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

public class ListView<T extends ListItemContent> extends WindowView {
   public T selectedItem;
   public Consumer<T> deleteCallback;
   @Nullable
   public ListView$Column sortColumn;
   public final List<ListView$Column> columns;
   public final ListView$ListItemView itemView;
   public final List<T> items;
   public boolean sortAscending;

   public ListView(String var1, Window var2, List<T> var3) {
      Window var15 = var2;
      ListView var16 = this;
      WindowView.Ť();
      int var10010 = 3 >> 1;
      this(var1, var15, new ArrayList<>());
      var16.columns = new ArrayList<>();
      Object var11 = null;
      var16.sortColumn = (ListView$Column)var11;
      boolean var10012 = true;
      int var12 = var10010;
      var16.sortAscending = (var12 != 0);
      Object var13 = null;
      var16.selectedItem = (T)var13;
      Object var14 = null;
      var16.deleteCallback = (Consumer<T>)var14;
      var16.items = var3;
      var16.itemView = new ListView$ListItemView(var16, var15, var16, var16.items);
      WindowView.add(var16.itemView);
   }

   public List<ListView$Column> getColumns() {
      return this.columns;
   }

   public void setDeleteCallback(Consumer<T> var1) {
      Consumer var9 = var1;
      ListView var10 = this;
      Consumer var8 = var9;
      var10.deleteCallback = var8;
   }

   public ListView$Column addColumn(String var1, Comparator<T> var2, double var3) {
      String var5 = var1;
      ListView var7 = this;
      ListView$Column var6 = new ListView$Column(var7, var5, var2, var3);
      List var10001 = var7.columns;
      List.add(var6);
      return var10001;
   }

   @Nullable
   public T getSelectedItem() {
      return this.selectedItem;
   }

   public void resort() {
      boolean var3 = WindowView.Rusherhack$155();
      ListView var4 = this;
      if (var4.sortColumn != null) {
         ListView$Column var10001 = var4.sortColumn;
         Comparator var5 = ListView$Column.getComparator();
         if (((ListView)var10001).sortAscending) {
            List.sort(var5);
         } else {
            List.sort(Comparator.reversed());
         }
      }
   }

   public ListView$Column addColumn(String var1) {
      String var2 = var1;
      ListView var4 = this;
      ListView$Column var3 = new ListView$Column(var4, var2);
      List var10001 = var4.columns;
      List.add(var3);
      return var10001;
   }

   public void sortByColumn(ListView$Column var1) {
      boolean var4 = WindowView.Ť();
      ListView$Column var12 = var1;
      ListView var13 = this;
      if (var13.sortColumn == var12) {
         int var10001;
         if (!var13.sortAscending) {
            var10001 = 3 & 5;
            int var10003 = 3 & 5;
         } else {
            var10001 = 0;
            boolean var14 = true;
         }

         int var9 = var10001;
         var13.sortAscending = (var9 != 0);
      } else {
         int var10002 = 4 ^ 5;
         ListView$Column var10 = var12;
         var13.sortColumn = var10;
         boolean var10004 = true;
         int var11 = var10002;
         var13.sortAscending = (var11 != 0);
      }

      resort();
   }

   @Override
   public void renderViewContent(double var1, double var3) {
      WindowView.getViewHandler();
      double var11 = var3;
      double var13 = var1;
      WindowViewHandlerBase.handleRenderViewContent(this.itemView, var13, var11);
   }

   @Nullable
   public ListView$Column getSortColumn() {
      return this.sortColumn;
   }

   public double getColumnWidth(ListView$Column var1) {
      ListView var2 = this;
      getColumns();
      List.stream();
      double var10004 = Stream.mapToDouble(var0 -> var0.Չ) / DoubleStream.sum();
      return var2 * WindowView.getViewWidth();
   }

   public ListView$ListItemView getItemView() {
      return this.itemView;
   }

   public void setSelectedItem(ListItemContent var1) {
      ListItemContent var9 = var1;
      ListView var10 = this;
      ListItemContent var8 = var9;
      var10.selectedItem = (T)var8;
   }

   public ListView$Column addColumn(String var1, double var2) {
      String var4 = var1;
      ListView var6 = this;
      ListView$Column var5 = new ListView$Column(var6, var4, var2);
      List var10001 = var6.columns;
      List.add(var5);
      return var10001;
   }

   public boolean isSortAscending() {
      return this.sortAscending;
   }
}
