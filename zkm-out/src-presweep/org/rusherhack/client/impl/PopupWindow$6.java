package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.notification.type.Notification;

public final class PopupWindow$6 extends PopupWindow {
   private static final Map j = new HashMap(13);

   public PopupWindow$6(ResizeableWindowImpl7 var1, boolean var2) {
      PopupWindow$6 var6;
      label20: {
         boolean var5 = ResizeableWindowImpl3.Σ();
         var6 = this;
         String var10001 = Notification.$("\u0016F/\u0003}P");
         int var10004 = 2 ^ 3;
         Object[] var10002 = new Object[2 ^ 3];
         int var21 = 1;
         var21 = 3 ^ 3;
         boolean var10006 = true;
         var10002[var21] = var2 ? InputBuilder.$("r[]LZM") : Notification.$("f6F5Z");
         this(String.format(var10001, var10002), var1, 130.0, 50.0);
         WindowView var16;
         WindowView var10000 = var16 = var6.rootView;
         if (var5) {
            if (!(var6.rootView instanceof SimpleView)) {
               break label20;
            }

            var10000 = var16;
         }

         SimpleView var18 = (SimpleView)var10000;
         SimpleView.setContentPadding(5.0);
      }

      TextComponent var19 = new TextComponent(var6, InputBuilder.$("|GLFGUDQ\u0013"));
      int var23 = 3 ^ 3;
      boolean var10008 = true;
      TextFieldComponent var17 = new TextFieldComponent(var6, "", 100.0, (var23 != 0));
      ComboContent var7 = new ComboContent(var6);
      ComboContent.addContent(var19);
      ComboContent$AnchorSide var12 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var7, var12);
      String var24 = Notification.$("b<G");
      TextFieldComponent var15 = var17;
      boolean var14 = var2;
      PopupWindow$6 var13 = var6;
      ButtonComponent var20 = new ButtonComponent(var6, var24, () -> var13.lambda$new$0(var14, var15));
      ButtonComponent.setPredicate(var1x -> lambda$new$1(var17, var1x));
      PopupWindow.addContent(var7);
      PopupWindow.addContent((WindowContent)var6);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
