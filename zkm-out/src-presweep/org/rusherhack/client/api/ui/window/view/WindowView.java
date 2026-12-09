package org.rusherhack.client.api.ui.window.view;

import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;

public abstract class WindowView extends WindowContent implements INamed {
   public double viewWidth;
   public double viewHeight;
   public List<? extends WindowContent> contentList;
   public String viewName;
   private static boolean EventCancellableImpl18;

   @Override
   public double getHeight() {
      return this.viewHeight;
   }

   public void setViewWidth(double var1) {
      double var9 = var1;
      this.viewWidth = var9;
   }

   public WindowView(String var1, Window var2, List<? extends WindowContent> var3) {
      List var12 = var3;
      WindowView var13 = this;
      this(var2);
      String var10 = var1;
      var13.viewName = var10;
      List var11 = var12;
      var13.contentList = var11;
   }

   public void remove(WindowContent var1) {
      WindowContent var2 = var1;
      getContent();
      List.remove(var2);
   }

   @Override
   public String getName() {
      return this.viewName;
   }

   public double getViewHeight() {
      return getHeight();
   }

   @Override
   public void tick() {
      Iterator var4 = List.iterator();

      while (Iterator.hasNext()) {
         WindowContent var10003 = (WindowContent)Iterator.next();
         ITickable.tick();
      }
   }

   public double getViewWidth() {
      return getWidth();
   }

   public WindowView(Window var1, List<? extends WindowContent> var2) {
      List var3 = var2;
      WindowView var4 = this;
      this("unnamed", var1, var3);
   }

   @Override
   public double getWidth() {
      return this.viewWidth;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      Iterator var9 = List.iterator();

      while (Iterator.hasNext()) {
         WindowContent var10003 = (WindowContent)Iterator.next();
         IClickable.mouseReleased(var1, var3, var5);
      }
   }

   public void setViewHeight(double var1) {
      double var9 = var1;
      this.viewHeight = var9;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      WindowView var11 = this;
      Object var10000 = 3 >> 2;
      boolean var10002 = true;
      Object var10 = var10000;
      Rusherhack$155();
      List var10001 = var11.contentList;
      Iterator var12 = List.iterator();
      List var9 = var10001;

      while (true) {
         if (Iterator.hasNext()) {
            var13 = var12;
            WindowContent var10003 = (WindowContent)Iterator.next();
            Object var10004 = IScrollable.mouseScrolled(var1, var3, var5);
            if (var9 == false) {
               break;
            }

            if (var9 != false) {
               if (var10004 == false) {
                  continue;
               }

               var10004 = 3 & 5;
               int var10006 = 3 & 5;
            }

            var10 = var10004;
            if (var9 != false) {
               continue;
            }
         }

         var13 = (Iterator)var10;
         break;
      }

      return (boolean)var13;
   }

   public List<WindowContent> getContent() {
      return this.contentList;
   }

   @Override
   public void unfocus() {
      Iterator var4 = List.iterator();

      while (Iterator.hasNext()) {
         WindowContent var10003 = (WindowContent)Iterator.next();
         WindowContent.unfocus();
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var17 = var5;
      WindowView var18 = this;
      getViewHandler();
      int var12 = var17;
      double var14 = var3;
      double var16 = var1;
      return WindowViewHandlerBase.handleViewMouseClicked(var18, var16, var14, var12);
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      boolean var10000 = Rusherhack$155();
      Object var10001 = 5 >> 3;
      boolean var10003 = true;
      Object var7 = var10001;
      boolean var6 = var10000;
      Iterator var9 = List.iterator();

      Iterator var10002;
      while (true) {
         if (Iterator.hasNext()) {
            var10002 = var9;
            WindowContent var10 = (WindowContent)Iterator.next();
            Object var10004 = ITypeable.keyTyped(var1, var2, var3);
            if (!var6) {
               break;
            }

            if (var6) {
               if (var10004 == false) {
                  continue;
               }

               var10004 = 4 ^ 5;
               int var10006 = 4 ^ 5;
            }

            var7 = var10004;
            if (var6) {
               continue;
            }
         }

         var10002 = (Iterator)var7;
         break;
      }

      return (boolean)var10002;
   }

   public void setContentList(List<? extends WindowContent> var1) {
      List var9 = var1;
      WindowView var10 = this;
      List var8 = var9;
      var10.contentList = var8;
   }

   public abstract void renderViewContent(double var1, double var3);

   @Override
   public boolean charTyped(char var1) {
      WindowView var6 = this;
      Ť();
      Object var10001 = 3 >> 2;
      boolean var10003 = true;
      Object var5 = var10001;
      var10001 = var6.contentList;
      Iterator var7 = List.iterator();
      List var4 = (List)var10001;

      Iterator var10002;
      while (true) {
         if (Iterator.hasNext()) {
            var10002 = var7;
            WindowContent var9 = (WindowContent)Iterator.next();
            Object var10004 = ITypeable.charTyped(var1);
            if (var4 != false) {
               break;
            }

            if (var4 == false) {
               if (var10004 == false) {
                  continue;
               }

               var10004 = 4 ^ 5;
               int var10006 = 4 ^ 5;
            }

            var5 = var10004;
            if (var4 == false) {
               continue;
            }
         }

         var10002 = (Iterator)var5;
         break;
      }

      return (boolean)var10002;
   }

   public WindowViewHandlerBase getViewHandler() {
      RusherHackAPI.getWindowManager();
      IWindowManager.getWindowHandler();
      return WindowHandlerBase.getViewHandler();
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      var5 = this;
      synchronized (getContent()) {
         IRenderer2D var8 = WindowContent.getRenderer();
         WindowContent.getX();
         WindowContent.getY();
         IScissorable.scissorBox((double)var5, getWidth(), (double)var5, getHeight());
         getViewHandler();
         double var14 = var3;
         double var16 = var1;
         WindowViewHandlerBase.handleRenderViewContent(var5, var16, var14);
         IScissorable.popScissorBox();
      }
   }

   public void add(WindowContent var1) {
      WindowContent var2 = var1;
      getContent();
      List.add(var2);
   }

   public WindowHandlerBase getHandler() {
      RusherHackAPI.getWindowManager();
      return IWindowManager.getWindowHandler();
   }

   public static void ӷ(boolean var0) {
      EventCancellableImpl18 = var0;
   }

   public static boolean Rusherhack$155() {
      return EventCancellableImpl18;
   }

   public static boolean Ť() {
      boolean var0 = Rusherhack$155();
      return !var0;
   }

   static {
      if (!Rusherhack$155()) {
         ӷ(true);
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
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
