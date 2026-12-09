package org.rusherhack.client.api.ui.window;

import com.google.common.collect.ImmutableList;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.setting.Setting;

public abstract class WindowHandlerBase extends ElementHandlerBase<Window> {
   @Override
   public void initialize() {
   }

   public void renderElement(Window var1, RenderContext var2, double var3, double var5) {
      RenderContext var34 = var2;
      WindowHandlerBase var37 = this;
      WindowViewHandlerBase.y();
      IRenderer2D var10 = IRenderable2D.getRenderer();
      RenderContext.pose();
      RenderContext var9 = var34;
      boolean var11;
      if (!(var11 = IRenderer2D.isBuilding())) {
         RenderContext.graphics();
         IFontRenderer var25 = IRenderable2D.getFontRenderer();
         IRenderer2D.begin((class_332)var37, var25);
      }

      WindowView var35 = Window.getRootView();
      double var26 = var5;
      double var28 = var3;
      renderWindowFrame(var1, var28, var26);
      int var36 = getFramePadding(WindowHandlerBase$WindowSide.LEFT);
      int var12 = getFramePadding(WindowHandlerBase$WindowSide.TOP);
      double var13 = ElementBase.getX() + var36;
      double var15 = ElementBase.getY() + var12;
      double var10011 = Window.getWidth() - var36;
      double var17 = var37 - getFramePadding(WindowHandlerBase$WindowSide.RIGHT);
      double var10012 = Window.getHeight() - var12;
      double var19 = var37 - getFramePadding(WindowHandlerBase$WindowSide.BOTTOM);
      WindowContent.setX(var13);
      WindowContent.setY(var15);
      WindowView.setViewWidth(var17);
      WindowView.setViewHeight((double)var35);
      IScissorable.scissorBox(var13, var15, var17, var19);
      getContentHandler();
      Object var29 = null;
      double var31 = var5;
      double var33 = var3;
      WindowContentHandlerBase.handleRenderContent(var35, var33, var31, (WindowView)var29);
      IScissorable.popScissorBox();
      if (var10 == false) {
         IRenderer2D.end();
      }

      if (var9 == null) {
         Setting.Ǭ(!Setting.ResizeableWindowImpl3());
      }
   }

   public boolean isElementHovered(Window var1, double var2, double var4) {
      Window var17 = var1;
      WindowViewHandlerBase.y();
      double var9 = ElementBase.getX();
      double var11 = ElementBase.getY();
      double var13 = Window.getWidth();
      double var15 = Window.getHeight();
      Window var8 = var17;
      double var19;
      int var10004 = (var19 = var2 - var9) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
      if (var8 != null) {
         if (var10004 >= 0) {
            double var20;
            var10004 = (var20 = var2 - (var9 + var13)) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
            if (var8 == null) {
               return (var10004 != 0);
            }

            if (var10004 <= 0) {
               double var21;
               var10004 = (var21 = var4 - var11) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
               if (var8 == null) {
                  return (var10004 != 0);
               }

               if (var10004 >= 0) {
                  double var22;
                  var10004 = (var22 = var4 - (var11 + var15)) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                  if (var8 == null) {
                     return (var10004 != 0);
                  }

                  if (var10004 <= 0) {
                     int var18 = 2 ^ 3;
                     return true ^ true;
                  }
               }
            }
         }

         var10004 = 0;
         boolean var10006 = true;
      }

      return (var10004 != 0);
   }

   @Override
   public boolean charTyped(char var1) {
      String var4 = WindowViewHandlerBase.y();
      RusherHackAPI.getWindowManager();
      Window var6;
      if ((var6 = IWindowManager.getFocusedWindow()) != null) {
         return Window.charTyped(var1);
      }

      boolean var10003 = true;
      return false;
   }

   public boolean consumeElementMouseRelease(Window var1, double var2, double var4, int var6) {
      int var7 = var6;
      int var10002 = 3 >> 2;
      Window.mouseReleased(var2, var4, var7);
      boolean var10005 = true;
      Window.setDragging((boolean)var1, 0.0, 0.0);
      boolean var10004 = true;
      return (var10002 != 0);
   }

   @Override
   public void tick() {
      String var3 = WindowViewHandlerBase.y();
      RusherHackAPI.getWindowManager();
      IWindowManager.getVisibleWindows();
      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         Window var5 = (Window)Iterator.next();
         if (var3 != null && ElementHandlerBase.isEnabled(var5)) {
            Window.tick();
         }
      }
   }

   @Override
   public void consumeMouseRelease(double var1, double var3, int var5) {
      WindowViewHandlerBase.y();
      RusherHackAPI.getWindowManager();
      List var10002 = IWindowManager.getVisibleWindows();
      Iterator var20 = List.iterator();
      List var8 = var10002;

      label19:
      while (Iterator.hasNext()) {
         Window var10 = (Window)Iterator.next();

         do {
            int var15 = var5;
            double var17 = var3;
            double var19 = var1;
            if (!consumeElementMouseRelease(var10, var19, var17, var15)) {
               continue label19;
            }
         } while (var8 == null);

         return;
      }
   }

   public WindowHandlerBase() {
      int var10001 = 3 & 4;
      boolean var10003 = true;
      super((var10001 != 0));
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      String var6 = WindowViewHandlerBase.y();
      RusherHackAPI.getWindowManager();
      Window var8;
      if ((var8 = IWindowManager.getFocusedWindow()) != null) {
         return Window.keyTyped(var1, var2, var3);
      }

      boolean var10003 = true;
      return false;
   }

   @Override
   public List<Window> getElements() {
      RusherHackAPI.getWindowManager();
      return ImmutableList.copyOf(IFeatureManager.getFeatures());
   }

   public abstract void renderWindowFrame(Window var1, double var2, double var4);

   public abstract WindowContentHandlerBase getContentHandler();

   public abstract WindowViewHandlerBase getViewHandler();

   @Override
   public void consumeMouseMove(double var1, double var3) {
      String var7 = WindowViewHandlerBase.y();
      RusherHackAPI.getWindowManager();
      Window var9;
      if (var7 == null || (var9 = IWindowManager.getFocusedWindow()) != null) {
         Window.mouseMoved(var1, var3);
      }
   }

   public boolean consumeElementMouseClick(Window var1, double var2, double var4, int var6) {
      String var9 = WindowViewHandlerBase.y();
      Window var10 = var1;
      WindowHandlerBase var11 = this;
      if (Window.isHovered(var2, var4)) {
         int var10001 = 4 ^ 5;
         moveElementToTop(var10);
         int var10007 = 2 ^ 3;
         Window.setFocused(true ^ true);
         Window.mouseClicked(var2, var4, var6);
         boolean var10006 = true;
         return (boolean)var11;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public Color getWindowColor(Window var1) {
      RusherHackAPI.colors();
      Colors.primaryColor();
      Color var5 = ColorSetting.getValue();
      return Window.isFocused() ? var5 : Color.darker();
   }

   public void moveElementToTop(Window var1) {
      Window var2 = var1;
      RusherHackAPI.getWindowManager();
      IWindowManager.moveToTop(var2);
   }

   @Override
   public void renderElements(RenderContext var1, double var2, double var4) {
      RusherHackAPI.getWindowManager();
      IWindowManager.getVisibleWindows();
      Iterator var18 = List.iterator();

      while (Iterator.hasNext()) {
         Window var9 = (Window)Iterator.next();
         if (!Window.isHidden()) {
            double var14 = var4;
            double var16 = var2;
            RenderContext var17 = var1;
            renderElement(var9, var17, var16, var14);
         }
      }
   }

   @Override
   public void setDefaultPositions() {
   }

   @Override
   public boolean consumeMouseClick(double var1, double var3, int var5) {
      WindowHandlerBase var9 = this;
      WindowViewHandlerBase.y();
      RusherHackAPI.getWindowManager();
      List var10003 = IWindowManager.getVisibleWindows();
      ListIterator var21 = List.listIterator(List.size());
      List var8 = var10003;
      var10003 = 3 & 4;
      boolean var10005 = true;
      WindowHandlerBase var10 = var10003;

      while (true) {
         while (ListIterator.hasPrevious()) {
            Window var11 = (Window)ListIterator.previous();
            WindowHandlerBase var10006 = Window.isHidden();
            if (var8 == null) {
               return (boolean)var10006;
            }

            if (var8 != null) {
               if (var10006 != 0) {
                  continue;
               }

               var10006 = var10;
            }

            label64: {
               if (var8 != null) {
                  if (var10006 != 0) {
                     break label64;
                  }

                  var10006 = var9;
                  int var16 = var5;
                  double var18 = var3;
                  double var20 = var1;
                  consumeElementMouseClick(var11, var20, var18, var16);
               }

               if (var8 != null) {
                  if (var10006 == false) {
                     break label64;
                  }

                  var10006 = 5 >> 2;
                  int var10008 = 5 >> 2;
               }

               var10 = var10006;
               if (var8 != null) {
                  continue;
               }
            }

            int var10007 = 3 >> 2;
            boolean var10009 = true;
            Window.setFocused((var10007 != 0));
            if (var8 == null) {
               break;
            }
         }

         boolean var10004 = false;
         return true;
      }
   }

   public abstract int getFramePadding(WindowHandlerBase$WindowSide var1);

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
