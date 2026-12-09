package org.rusherhack.client.api.ui.window.content;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;

public abstract class WindowContent implements IClickable, ITypeable, IScrollable, ITickable {
   public double y;
   public final Window window;
   public double x;
   public List<ContextAction> contextMenu;
   private static int[] Rusherhack$284;

   public abstract void renderContent(double var1, double var3, WindowView var5);

   public List<ContextAction> getContextMenu() {
      return this.contextMenu;
   }

   public IFontRenderer getFontRenderer() {
      return Window.getFontRenderer();
   }

   public IRenderer2D getRenderer() {
      return Window.getRenderer();
   }

   public void unfocus() {
   }

   public double getX() {
      return this.x;
   }

   public WindowContent(Window var1) {
      Window var9 = var1;
      WindowContent var10 = this;
      super();
      ArrayList var8 = new ArrayList();
      var10.contextMenu = var8;
      var10.window = var9;
   }

   public abstract double getHeight();

   public Window getWindow() {
      return this.window;
   }

   public double getY() {
      return this.y;
   }

   public double setX(double var1) {
      double var9;
      double var10000 = var9 = var1;
      this.x = var9;
      return var10000;
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      int[] var7 = ǭ();
      int var10001 = Window.isHovered(var1, var3);
      if (var7 == null) {
         if (var10001) {
            double var10;
            var10001 = (var10 = var1 - this.x) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (var7 != null) {
               return (var10001 != 0);
            }

            if (var10001 >= 0) {
               double var11;
               int var10002 = (var11 = this.x - (this + getWidth())) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
               if (var7 != null) {
                  return (boolean)var1;
               }

               if (var10002 <= 0) {
                  double var12;
                  var10002 = (var12 = var3 - this.y) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
                  if (var7 != null) {
                     return (boolean)var1;
                  }

                  if (var10002 >= 0) {
                     double var13;
                     int var10003 = (var13 = this.y - (this + getHeight())) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                     if (var7 != null) {
                        return (boolean)var1;
                     }

                     if (var10003 <= 0) {
                        int var10005 = 3 & 5;
                        return true & true;
                     }
                  }
               }
            }
         }

         var10001 = 0;
         boolean var9 = true;
      }

      return (var10001 != 0);
   }

   public abstract double getWidth();

   public double setY(double var1) {
      double var9;
      double var10000 = var9 = var1;
      this.y = var9;
      return var10000;
   }

   public void setContextMenu(List<ContextAction> var1) {
      List var9 = var1;
      WindowContent var10 = this;
      List var8 = var9;
      var10.contextMenu = var8;
   }

   public static void Rusherhack$15(int[] var0) {
      Rusherhack$284 = var0;
   }

   public static int[] ǭ() {
      return Rusherhack$284;
   }

   static {
      if (ǭ() != null) {
         Rusherhack$15(new int[3]);
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }
}
