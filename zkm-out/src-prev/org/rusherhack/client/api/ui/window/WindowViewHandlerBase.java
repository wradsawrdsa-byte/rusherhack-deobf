package org.rusherhack.client.api.ui.window;

import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;

public abstract class WindowViewHandlerBase {
   public final WindowHandlerBase windowHandler;
   private static String Û;

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (3 ^ 5) << 4 ^ 2 << 2 ^ 4 ^ 5;
      int var10001 = 5 << 4 ^ 3 << (3 & 5);
      int var10002 = 3 << 3 ^ 3 >> 1;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (5 >> 2);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      Object var10 = var13;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public boolean handleViewMouseClicked(WindowView var1, double var2, double var4, int var6) {
      String var10000 = y();
      Object var10001 = 2 & 5;
      boolean var10003 = true;
      Object var10 = var10001;
      String var9 = var10000;
      WindowView.getContent();
      Iterator var23 = List.iterator();

      while (true) {
         if (Iterator.hasNext()) {
            var24 = var23;
            WindowContent var12 = (WindowContent)Iterator.next();
            WindowHandlerBase.getContentHandler();
            WindowView var17 = var1;
            int var18 = var6;
            double var20 = var4;
            double var22 = var2;
            Object var10006 = WindowContentHandlerBase.handleMouseClicked(var12, var22, var20, var18, var17);
            if (var9 == null) {
               break;
            }

            if (var9 != null) {
               if (var10006 == false) {
                  continue;
               }

               var10006 = 5 >> 2;
               int var10008 = 5 >> 2;
            }

            var10 = var10006;
            if (var9 != null) {
               continue;
            }
         }

         var24 = (Iterator)var10;
         break;
      }

      return (boolean)var24;
   }

   public void handleRenderViewContent(WindowView var1, double var2, double var4) {
      WindowView.renderViewContent(var2, var4);
   }

   public WindowViewHandlerBase(WindowHandlerBase var1) {
      WindowHandlerBase var2 = var1;
      WindowViewHandlerBase var3 = this;
      super();
      var3.windowHandler = var2;
   }

   public static void Ъ(String var0) {
      Û = var0;
   }

   public static String y() {
      return Û;
   }

   static {
      if (y() == null) {
         Ъ("bcEZpc");
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
