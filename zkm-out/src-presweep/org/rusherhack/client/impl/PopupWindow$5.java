package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;

public final class PopupWindow$5 extends PopupWindow {
   private static final Map j = new HashMap(13);

   public PopupWindow$5(ResizeableWindowImpl6 var1) {
      label16: {
         boolean var4 = ResizeableWindowImpl3.FileOutput$2();
         ResizeableWindowImpl6 var9 = var1;
         var14 = this;
         this(PlayerReference.$(")\u0014\u000f\u0007\u001e\u0003J6\u0018\t\f\u000f\u0006\u0003"), var9, 130.0, 80.0);
         WindowView var5;
         WindowView var16 = var5 = var14.rootView;
         if (!var4) {
            if (!(var14.rootView instanceof SimpleView)) {
               break label16;
            }

            var16 = var5;
         }

         SimpleView var10 = (SimpleView)var16;
         SimpleView.setContentPadding(10.0);
      }

      ComboContent var11 = new ComboContent(var14);
      TextFieldComponent var15 = new TextFieldComponent(var14, 100.0);
      ComboContent.addContent(new TextComponent(var14, RenderContext.$("\u000bk(o\u007f*")));
      ComboContent.addContent(var11);
      PopupWindow.addContent(var11);
      String var10008 = PlayerReference.$(")\t\u001a\u001fJ%\u001f\u0014\u0018\u0003\u0004\u0012");
      int var10011 = 3 >> 1;
      CheckBoxComponent var12;
      PopupWindow.addContent(var12 = new CheckBoxComponent(var14, var10008, (3 >> 1 != 0)));
      var10008 = RenderContext.$("\u0006x k1o");
      CheckBoxComponent var8 = var12;
      TextFieldComponent var7 = var15;
      PopupWindow$5 var6 = var14;
      ButtonComponent var13 = new ButtonComponent(var14, var10008, () -> var6.lambda$new$0(var7, var8));
      PopupWindow.addContent(var13);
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
