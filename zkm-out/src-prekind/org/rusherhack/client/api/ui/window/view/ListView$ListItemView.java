package org.rusherhack.client.api.ui.window.view;

import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;

public final class ListView$ListItemView extends ScrollableView {
   private final ListView C_01DA;

   public ListView$ListItemView(ListView var1, Window var2, ListView var3, List var4) {
      List var17 = var4;
      ListView$ListItemView var18 = this;
      var18.this$0 = var1;
      this(var2, var17);
      var18.C_01DA = var3;
      double var11;
      double var10002 = var11 = 0.0;
      var18.leftPadding = var11;
      double var13;
      double var10001 = var13 = var10002;
      var18.topPadding = var13;
      double var15 = var10001;
      var18.contentPadding = var15;
   }

   @Override
   public double getWidth() {
      return super.getWidth();
   }

   @Override
   public double getHeight() {
      return super.getHeight();
   }

   public ListView getListView() {
      return this.C_01DA;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      boolean var6 = WindowView.Rusherhack$155();
      int var7 = var1;
      ListView$ListItemView var10 = this;
      ListView$ListItemView var11 = var10.keyTyped(var7, var2, var3);
      if (var6) {
         if (var11 != false) {
            int var12 = 2 ^ 3;
            return true ^ true;
         }

         var11 = var10;
         WindowContent.getWindow();
         Window.isFocused();
      }

      if (var6) {
         if (var11 != false) {
            ListView var18 = var10.C_01DA;
            if (ListView.getSelectedItem() != null) {
               if (!var6) {
                  return (boolean)var18;
               }

               switch (var7) {
                  case 261:
                     while (false) {
                     }

                     ListView var10003 = var10.C_01DA;
                     WindowView.remove(ListView.getSelectedItem());
                     if (!var6 || ((ListView$ListItemView)var10003).this$0.deleteCallback != null) {
                        Consumer.accept(ListView.getSelectedItem());
                     }

                     boolean var16 = true;
                     return true;
                  case 262:
                  case 263:
                  default:
                     break;
                  case 264:
                     WindowView.getContent();
                     int var9 = List.indexOf(ListView.getSelectedItem());
                     List var13 = WindowView.getContent();
                     int var10007 = List.size();
                     int var17 = 3 >> 1;
                     var10007 -= 3 >> 1;
                     if (var6) {
                        if (var13 < var10007) {
                           WindowView.getContent();
                           int var10012 = 3 & 5;
                           ListView.setSelectedItem((ListItemContent)List.get(var9 + (3 & 5)));
                        }

                        var13 = true;
                        boolean var15 = true;
                     }

                     return (boolean)var13;
                  case 265:
                     WindowView.getContent();
                     int var8;
                     int var10004 = var8 = List.indexOf(ListView.getSelectedItem());
                     if (var6) {
                        if (var10004 > 0) {
                           WindowView.getContent();
                           int var10010 = 4 ^ 5;
                           ListView.setSelectedItem((ListItemContent)List.get(var8 - (4 ^ 5)));
                        }

                        var10004 = 1;
                        boolean var10006 = true;
                     }

                     return (var10004 != 0);
               }
            }
         }

         var11 = false;
         boolean var10002 = true;
      }

      return (boolean)var11;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
