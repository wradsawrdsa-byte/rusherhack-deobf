package org.rusherhack.client.api.ui.window;

import net.minecraft.IdentifierException;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IClickable;

public abstract class WindowContentHandlerBase {
   public abstract void renderComboBox(ComboBoxComponent var1, double var2, double var4, WindowView var6);

   public void handleRenderContent(WindowContent var1, double var2, double var4, WindowView var6) {
      String var9 = WindowViewHandlerBase.y();
      WindowContent var40 = var1;
      if (var40 instanceof ButtonComponent var44) {
         WindowView var15 = var6;
         double var17 = var4;
         double var19 = var2;
         renderButton(var44, var19, var17, var15);
      } else if (var40 instanceof CheckBoxComponent var43) {
         WindowView var20 = var6;
         double var22 = var4;
         double var24 = var2;
         renderCheckBox(var43, var24, var22, var20);
      } else if (var40 instanceof ComboBoxComponent var42) {
         WindowView var25 = var6;
         double var27 = var4;
         double var29 = var2;
         renderComboBox(var42, var29, var27, var25);
      } else if (var40 instanceof TextFieldComponent var10) {
         WindowView var30 = var6;
         double var32 = var4;
         double var34 = var2;
         renderTextField(var10, var34, var32, var30);
      } else if (var40 instanceof ListItemContent var41) {
         WindowView var35 = var6;
         double var37 = var4;
         double var39 = var2;
         renderListItem(var41, var39, var37, var35);
      } else {
         WindowContent.renderContent(var2, var4, var6);
      }
   }

   public abstract void renderButton(ButtonComponent var1, double var2, double var4, WindowView var6);

   public abstract void renderCheckBox(CheckBoxComponent var1, double var2, double var4, WindowView var6);

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 4 << 4 ^ 3;
      int var10001 = (2 ^ 5) << 4 ^ 5 << (4 ^ 5);
      int var10002 = 4 << 4 ^ 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (2 ^ 3);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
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

   public boolean handleMouseClicked(WindowContent var1, double var2, double var4, int var6, WindowView var7) {
      int var8 = var6;
      return IClickable.mouseClicked(var2, var4, var8);
   }

   public abstract void renderTextField(TextFieldComponent var1, double var2, double var4, WindowView var6);

   public abstract void renderListItem(ListItemContent var1, double var2, double var4, WindowView var6);

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
