package org.rusherhack.client.api.ui.panel;

import java.util.ArrayList;
import java.util.List;

public abstract class PanelItemBase<T extends IPanelItem> implements IPanelItem {
   public final T parent;
   public final List<T> subItems;
   public final PanelBase<?> panel;
   private static int f;

   public PanelBase<?> getPanel() {
      return this.panel;
   }

   public PanelItemBase(PanelBase<?> var1, T var2) {
      IPanelItem var3 = var2;
      var2 = this;
      super();
      var2.subItems = new ArrayList<>();
      var2.panel = var1;
      var2.parent = (T)var3;
   }

   public List<T> getSubItemList() {
      return this.subItems;
   }

   public void addSubItem(T var1) {
      IPanelItem var2 = var1;
      List.add(var2);
   }

   public T getParent() {
      return this.parent;
   }

   public static void Ɔ(int var0) {
      f = var0;
   }

   public static int ʘ() {
      return f;
   }

   public static int ϯ() {
      int var0 = ʘ();
      return 0;
   }

   static {
      if (ʘ() == 0) {
         Ɔ(26);
      }
   }
}
