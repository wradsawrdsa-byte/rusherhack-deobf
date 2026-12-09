package org.rusherhack.client.api.ui.window.content;

import it.unimi.dsi.fastutil.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.setting.Setting;

public final class ComboContent extends WindowContent {
   private final List<Pair<WindowContent, ComboContent$AnchorSide>> Rusherhack$144;
   private WindowView ListHudElementImpl2;

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      Iterator var9 = List.iterator();

      while (Iterator.hasNext()) {
         Pair var10003 = (Pair)Iterator.next();
         WindowContent var10004 = (WindowContent)Pair.left();
         IClickable.mouseReleased(var1, var3, var5);
      }
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      ComboContent var10 = this;
      WindowContent.ǭ();
      List var10001 = var10.Rusherhack$144;
      Iterator var11 = List.iterator();
      List var9 = var10001;

      while (Iterator.hasNext()) {
         Pair var10003 = (Pair)Iterator.next();
         WindowContent var10004 = (WindowContent)Pair.left();
         int var10005 = IScrollable.mouseScrolled(var1, var3, var5);

         while (var10005 != 0) {
            var10005 = 4 ^ 5;
            int var10007 = 4 ^ 5;
            if (var9 == null) {
               return (var10005 != 0);
            }
         }
      }

      boolean var12 = true;
      return false;
   }

   @Override
   public double getWidth() {
      int[] var3 = WindowContent.ǭ();
      return this.ListHudElementImpl2 != null ? WindowView.getViewWidth() - 1.0 : 0.0;
   }

   @Override
   public boolean charTyped(char var1) {
      ComboContent var5 = this;
      WindowContent.ǭ();
      List var10001 = var5.Rusherhack$144;
      Iterator var6 = List.iterator();
      List var4 = var10001;

      while (Iterator.hasNext()) {
         Pair var10003 = (Pair)Iterator.next();
         WindowContent var10004 = (WindowContent)Pair.left();
         int var10005 = ITypeable.charTyped(var1);

         while (var10005 != 0) {
            var10005 = 3 >> 1;
            int var10007 = 3 >> 1;
            if (var4 == null) {
               return (var10005 != 0);
            }
         }
      }

      boolean var7 = true;
      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      ComboContent var9 = this;
      WindowContent.ǭ();
      double var10004 = 2.0;
      WindowView var29 = var5;
      var9.ListHudElementImpl2 = var29;
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = getWidth();
      double var17 = getWidth();
      int var39 = 5 >> 3;
      boolean var10006 = true;
      int var35 = var39;
      List var10003 = var9.Rusherhack$144;
      Iterator var10 = List.iterator();
      List var8 = var10003;

      while (true) {
         if (Iterator.hasNext()) {
            Pair var19 = (Pair)Iterator.next();
            var40 = Pair.left() instanceof TextFieldComponent;
            if (var8 != null) {
               break;
            }

            if (var40 == false) {
               var17 = (WindowContent)Pair.left() - (WindowContent.getWidth() + 2.0);
               if (var8 == null) {
                  continue;
               }

               Setting.Ǭ(!Setting.ԉ());
            }

            var35++;
            if (var8 == null) {
               continue;
            }
         }

         var17 /= var35;
         var10 = List.iterator();
         var40 = Iterator.hasNext();
         break;
      }

      while (var40 != false) {
         var40 = var10;
         Pair var37 = (Pair)Iterator.next();
         WindowContent var36 = (WindowContent)Pair.left();
         ComboContent$AnchorSide var20 = (ComboContent$AnchorSide)Pair.right();
         if (var8 == null && var36 instanceof TextFieldComponent var21) {
            TextFieldComponent.setWidth(var17);
         }

         double var38 = WindowContent.getWidth();
         double var23 = WindowContent.getHeight();
         if (var20 == ComboContent$AnchorSide.LEFT) {
            WindowContent.setX(var9.x + var11);
            var11 += var38 + 2.0;
         } else {
            WindowContent.setX(var9 + getWidth() - var13 - var38);
            var13 += var38 + 2.0;
         }

         WindowContent.setY(var9 + getHeight() / 2.0 - var23 / 2.0);
         var15 -= var38 + 2.0;
         RusherHackAPI.getWindowManager();
         IWindowManager.getWindowHandler();
         WindowHandlerBase.getContentHandler();
         WindowView var30 = var5;
         double var32 = var3;
         double var34 = var1;
         WindowContentHandlerBase.handleRenderContent(var36, var34, var32, var30);
         Iterator.hasNext();
      }
   }

   @Override
   public double getHeight() {
      ComboContent var4 = this;
      Object var10000 = 5 >> 3;
      boolean var10002 = true;
      Object var8 = var10000;
      WindowContent.ǭ();
      List var10001 = var4.Rusherhack$144;
      Iterator var5 = List.iterator();
      List var3 = var10001;

      while (true) {
         if (Iterator.hasNext()) {
            var9 = var5;
            Pair var10003 = (Pair)Iterator.next();
            WindowContent var10004 = (WindowContent)Pair.left();
            double var6;
            double var11;
            Object var10005 = (var11 = (var6 = WindowContent.getHeight()) - (double)var8) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
            if (var3 != null) {
               break;
            }

            if (var3 == null) {
               if (var10005 <= 0) {
                  continue;
               }

               var10005 = (int)var6;
            }

            var8 = var10005;
            if (var3 == null) {
               continue;
            }
         }

         var9 = (Iterator)var8;
         break;
      }

      double var10 = (double)var9;
      if (Setting.ԉ()) {
         WindowContent.Rusherhack$15(new int[4]);
      }

      return var10;
   }

   public void addContent(WindowContent var1, ComboContent$AnchorSide var2) {
      ComboContent$AnchorSide var3 = var2;
      List.add(Pair.of(var1, var3));
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      ComboContent var9 = this;
      WindowContent.ǭ();
      List var10001 = var9.Rusherhack$144;
      Iterator var21 = List.iterator();
      List var8 = var10001;

      while (Iterator.hasNext()) {
         Pair var10 = (Pair)Iterator.next();
         RusherHackAPI.getWindowManager();
         IWindowManager.getWindowHandler();
         WindowHandlerBase.getContentHandler();
         WindowContent var10007 = (WindowContent)Pair.left();
         WindowView var15 = var9.ListHudElementImpl2;
         int var16 = var5;
         double var18 = var3;
         double var20 = var1;
         int var22 = WindowContentHandlerBase.handleMouseClicked(var10007, var20, var18, var16, var15);

         while (var22 != 0) {
            var22 = 4 ^ 5;
            int var10009 = 4 ^ 5;
            if (var8 == null) {
               return (var22 != 0);
            }
         }
      }

      boolean var10004 = true;
      return false;
   }

   public ComboContent(Window var1) {
      Window var2 = var1;
      ComboContent var3 = this;
      this(var2);
      var3.Rusherhack$144 = new ArrayList<>();
   }

   public void addContent(WindowContent var1) {
      WindowContent var9 = var1;
      ComboContent$AnchorSide var8 = ComboContent$AnchorSide.LEFT;
      addContent(var9, var8);
   }

   public List<Pair<WindowContent, ComboContent$AnchorSide>> getContents() {
      return this.Rusherhack$144;
   }

   @Override
   public void unfocus() {
      Iterator var4 = List.iterator();

      while (Iterator.hasNext()) {
         Pair var10003 = (Pair)Iterator.next();
         WindowContent var10004 = (WindowContent)Pair.left();
         WindowContent.unfocus();
      }
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      ComboContent var7 = this;
      WindowContent.ǭ();
      List var10001 = var7.Rusherhack$144;
      Iterator var8 = List.iterator();
      List var6 = var10001;

      while (Iterator.hasNext()) {
         Pair var10003 = (Pair)Iterator.next();
         WindowContent var10004 = (WindowContent)Pair.left();
         int var10005 = ITypeable.keyTyped(var1, var2, var3);

         while (var10005 != 0) {
            var10005 = 5 >> 2;
            int var10007 = 5 >> 2;
            if (var6 == null) {
               return (var10005 != 0);
            }
         }
      }

      boolean var9 = true;
      return false;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
