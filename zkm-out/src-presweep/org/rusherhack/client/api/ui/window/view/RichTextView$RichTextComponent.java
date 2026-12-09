package org.rusherhack.client.api.ui.window.view;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_309;
import net.minecraft.class_5348;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.ItemUtils;

public final class RichTextView$RichTextComponent extends ParagraphComponent {
   private final class_2561 Module_E99F29;

   public RichTextView$RichTextComponent(Window var1, class_2561 var2) {
      class_2561 var3 = var2;
      RichTextView$RichTextComponent var4 = this;
      this(var1, ChatUtils.stripFormatting(var3.getString()));
      var4.Module_E99F29 = var3;
   }

   @Nullable
   @Override
   public List<ContextAction> getContextMenu() {
      RichTextView$RichTextComponent var3 = this;
      ArrayList var4 = new ArrayList();
      List.add(new ContextAction(ItemUtils.$("u\u001dF\u000b"), () -> class_309.method_1455(TextComponent.getText())));
      return var4;
   }

   public RichTextView$RichTextComponent(Window var1, String var2) {
      String var3 = var2;
      RichTextView$RichTextComponent var4 = this;
      this(var1, var3);
      var4.Module_E99F29 = null;
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      boolean var8 = WindowView.Ť();
      WindowView var24 = var5;
      RichTextView$RichTextComponent var25 = this;
      if (var25.Module_E99F29 != null) {
         WindowView var13 = var24;
         var25.parent = var13;
         WindowContent.getFontRenderer();
         class_2561 var10003 = var25.Module_E99F29;
         Object var10004 = var25.x;
         double var10005 = var25.y;
         double var10006 = (double)var25.color;
         WindowView var10007 = var25.parent;
         double var10008 = WindowView.getViewWidth();
         double var14 = var25.lineSpacing;
         double var16 = var10008;
         WindowView var17 = var10007;
         double var19 = var10006;
         double var21 = var10005;
         double var22 = IFontRenderer.drawWrappedText((class_5348)var10004, var21, var19, (int)var17, var16, var14);
         ((ParagraphComponent)var10003).heightCache = var22;
      } else {
         var25.renderContent(var1, var3, var24);
      }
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
