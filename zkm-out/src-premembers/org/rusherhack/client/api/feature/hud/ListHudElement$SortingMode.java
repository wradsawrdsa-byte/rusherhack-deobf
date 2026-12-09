package org.rusherhack.client.api.feature.hud;

import java.util.Comparator;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.utils.Version;

public enum ListHudElement$SortingMode {
   ALPHABETICAL,
   LEXICOGRAPHICAL;

   public final Comparator<ListHudElement$ListItem> comparator;

   ListHudElement$SortingMode(Comparator<ListHudElement$ListItem> var3) {
      Comparator var4 = var3;
      ListHudElement$SortingMode var5 = this;
      this(var1, var2);
      var5.comparator = var4;
   }

   private static ListHudElement$SortingMode[] RichTextView$2() {
      int var10002 = 1;
      ListHudElement$SortingMode[] var10000 = new ListHudElement$SortingMode[2];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = LEXICOGRAPHICAL;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = ALPHABETICAL;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Version.$("!=51.7**,(%1.9!");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      LEXICOGRAPHICAL = new ListHudElement$SortingMode(Comparator.comparingDouble(var0x -> -ListHudElement$ListItem.getWidth()));
      var10002 = RenderImpl7.C_022D("QS@WQ]UKY\\QS");
      var10005 = 2 ^ 3;
      ALPHABETICAL = new ListHudElement$SortingMode(Comparator.comparing(ListHudElement$ListItem::toString));
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
