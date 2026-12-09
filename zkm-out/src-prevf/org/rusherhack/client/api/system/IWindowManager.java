package org.rusherhack.client.api.system;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.PinnableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.core.feature.IFeatureManager;

public interface IWindowManager extends IFeatureManager<Window> {
   IFontRenderer getFontRenderer();

   WindowHandlerBase getWindowHandler();

   IRenderer2D getRenderer();

   void popupWindow(Window var1);

   void closePopup(Window var1);

   void moveToTop(Window var1);

   @Nullable
   default Window getFocusedWindow() {
      boolean var3 = Colors$ColorMode.S();
      List var5 = null;
      List var10001 = var5 = getVisibleWindows();
      if (!var3) {
         if (List.isEmpty()) {
            return null;
         }

         int var10004 = List.size();
         int var10007 = 3 & 5;
         List.get(var10004 - (3 & 5));
      }

      Window var6 = null;
      return !var3 && !Window.isFocused() ? null : (var6 = (Window)var10001);
   }

   default List<Window> getVisibleWindows() {
      boolean var3 = Colors$ColorMode.S();
      Object var10001 = null;
      if (RusherHackAPI.getThemeManager() != IThemeManager.getWindowsScreen()) {
         var10001 = 2 ^ 3;
         int var10003 = 2 ^ 3;
      } else {
         var10001 = 0;
         boolean var9 = true;
      }

      Object var7 = var10001;
      ArrayList var5 = new ArrayList();
      IFeatureManager.getFeatures();
      Iterator var6 = Iterable.iterator();

      while (true) {
         Window var10005 = null;
         while (true) {
            if (!Iterator.hasNext()) {
               return var5;
            }

            var8 = (Window)Iterator.next();
            var10005 = (Window)var7;
            if (var3) {
               break;
            }

            if (var7 != 0) {
               var10005 = var8 instanceof PinnableWindow;
               if (!var3) {
                  if (var10005 == false) {
                     continue;
                  }

                  var10005 = (PinnableWindow)var8;
                  PinnableWindow.isPinned();
               }

               if (var3) {
                  break;
               }

               if (var10005 == false) {
                  continue;
               }
            }

            var10005 = var8;
            Window.isHidden();
            break;
         }

         if (!var3) {
            if (var10005 != false) {
               continue;
            }

            List.add(var8);
         }

         if (var3) {
            return var5;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
