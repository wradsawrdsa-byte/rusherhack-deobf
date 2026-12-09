package org.rusherhack.client.api.ui.window.view;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;

public class ScrollableView extends SimpleView {
   public boolean isDraggingScrollbarGrip;
   public double prevMax;
   public final Scrollbar scrollbar;
   public double dragDeltaY;
   private static final Map m = new HashMap(13);

   public boolean shouldAutoJumpToBottom() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public Scrollbar getScrollbar() {
      return this.scrollbar;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      int var13 = var5;
      ScrollableView var14 = this;
      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      int var12 = var10003;
      var14.isDraggingScrollbarGrip = (var12 != 0);
      var14.mouseReleased(var1, var3, var13);
   }

   @Override
   public double getTopOffset() {
      return -Scrollbar.getScrollOffset();
   }

   public void scrollToBottom() {
      getContentHeight();
      double var3 = this - WindowView.getHeight();
      int var10005 = 5 >> 2;
      Scrollbar.clamp((5 >> 2 != 0), var3, var3);
   }

   public void scrollToTop() {
      int var10003 = 5 >> 2;
      Scrollbar.clamp((5 >> 2 != 0), 0.0, 0.0);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      boolean var9 = WindowView.Ť();
      ScrollableView var10 = this;
      boolean var11;
      boolean var10000 = var11 = var10.mouseScrolled(var1, var3, var5);
      if (!var9) {
         if (!var10000) {
            boolean var10001 = WindowContent.isHovered(var1, var3);
            if (var9) {
               return (boolean)var10;
            }

            if (var10001) {
               boolean var10002 = canScroll();
               if (var9) {
                  return (boolean)var10;
               }

               if (var10002) {
                  double var10004 = -var5 * 20.0;
                  int var10005 = 3 >> 2;
                  boolean var10007 = true;
                  Scrollbar.scroll(var10004, (var10005 != 0));
                  int var10006 = 3 >> 1;
                  double var12 = 0.0;
                  Scrollbar.clamp((boolean)var10, getContentHeight(), var10 - WindowView.getHeight());
               }
            }
         }

         var10000 = var11;
      }

      return var10000;
   }

   public void setDraggingGrip(boolean var1, double var2) {
      boolean var13 = var1;
      ScrollableView var14 = this;
      boolean var10 = var13;
      var14.isDraggingScrollbarGrip = var10;
      double var11 = var2;
      var14.dragDeltaY = var11;
   }

   public boolean canScroll() {
      boolean var3 = WindowView.Rusherhack$155();
      getContentHeight();
      if (this > WindowView.getHeight()) {
         int var4 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   public boolean isDraggingScrollbarGrip() {
      return this.isDraggingScrollbarGrip;
   }

   @Override
   public void renderViewContent(double var1, double var3) {
      boolean var7;
      double var8;
      ScrollableView var10;
      Object var10004;
      label92: {
         var7 = WindowView.Rusherhack$155();
         var10 = this;
         getContentHeight();
         var8 = var10 - WindowView.getHeight();
         Scrollbar.getScrollOffset();
         double var23;
         var10004 = (var23 = var10.prevMax - (var10 - WindowView.getHeight() / 2.0)) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
         if (var7) {
            if (var10004 >= 0) {
               var10004 = 3 & 5;
               int var20 = 3 & 5;
               break label92;
            }

            var10004 = 0;
         }

         boolean var10006 = true;
      }

      ScrollableView var10005;
      label95: {
         Object var17 = var10004;
         var10.renderViewContent(var1, var3);
         var10005 = shouldAutoJumpToBottom();
         label85:
         if (var7) {
            label83:
            if (var10005 != false) {
               label80: {
                  double var24;
                  var10005 = (var24 = var10.prevMax - var8) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                  label79:
                  if (var7) {
                     if (var10005 != 0) {
                        var10005 = (ScrollableView)var17;
                        if (!var7) {
                           break label79;
                        }

                        if (var17 != false) {
                           break label80;
                        }
                     }

                     var10005 = var10;
                     if (!var7) {
                        break label80;
                     }

                     canScroll();
                  }

                  if (var10005 != 0) {
                     var10005 = var10;
                     boolean var21 = (var17 = WindowContent.getWindow()) instanceof ResizeableWindow;
                     if (!var7) {
                        break label85;
                     }

                     if (!var21) {
                        break label83;
                     }

                     boolean var10007 = ResizeableWindow.isResizing();
                     if (!var7) {
                        break label85;
                     }

                     if (!var10007) {
                        break label83;
                     }
                  }
               }

               int var10008 = 2 ^ 3;
               Scrollbar.clamp(true ^ true, var8, var8);
            }

            var10005 = var10;
            if (!var7) {
               break label95;
            }

            canScroll();
         }

         if (var10005 != false) {
            int var22 = 3 >> 1;
            Scrollbar.clamp((3 >> 1 != 0), 0.0, var8);
         }

         var10005 = var10;
      }

      double var15 = var8;
      var10005.prevMax = var15;
   }

   @Override
   public double getContentHeight() {
      boolean var3 = WindowView.Rusherhack$155();
      ScrollableView var6 = this;
      Object var4 = var6.topPadding;
      Iterator var8 = List.iterator();

      Iterator var10002;
      while (true) {
         if (!Iterator.hasNext()) {
            var10002 = (Iterator)var4;
            break;
         }

         var10002 = var8;
         WindowContent var7 = (WindowContent)Iterator.next();
         Object var10004 = var7 + (WindowContent.getHeight() + var6.contentPadding);
         if (!var3) {
            break;
         }

         var4 = var10004;
      }

      return (double)var10002;
   }

   public ScrollableView(Window var1, List<? extends WindowContent> var2) {
      List var14 = var2;
      ScrollableView var15 = this;
      int var10005 = 5 >> 3;
      this(var1, var14);
      boolean var10007 = true;
      int var9 = var10005;
      var15.isDraggingScrollbarGrip = (var9 != 0);
      double var10 = 0.0;
      var15.dragDeltaY = var10;
      double var12 = 0.0;
      var15.prevMax = var12;
      var15.scrollbar = new Scrollbar(new Animation(Easing.LINEAR, 100L));
   }

   public ScrollableView(String var1, Window var2, List<? extends WindowContent> var3) {
      List var15 = var3;
      ScrollableView var16 = this;
      int var10005 = 3 & 4;
      this(var1, var2, var15);
      boolean var10007 = true;
      int var10 = var10005;
      var16.isDraggingScrollbarGrip = (var10 != 0);
      double var11 = 0.0;
      var16.dragDeltaY = var11;
      double var13 = 0.0;
      var16.prevMax = var13;
      var16.scrollbar = new Scrollbar(new Animation(Easing.LINEAR, 100L));
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
