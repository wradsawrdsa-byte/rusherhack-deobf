package org.rusherhack.client.api.ui.window.content.component;

import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;

public final class CheckBoxComponent extends WindowContent {
   public Consumer<Boolean> valueConsumer;
   public boolean value;
   public String label;
   public final double size;

   public boolean getValue() {
      return this.value;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public void setLabel(String var1) {
      String var9 = var1;
      CheckBoxComponent var10 = this;
      String var8 = var9;
      var10.label = var8;
   }

   @Override
   public double getHeight() {
      return this.size;
   }

   public CheckBoxComponent(Window var1, double var2, String var4, boolean var5) {
      boolean var6 = var5;
      CheckBoxComponent var7 = this;
      this(var1, var2, var4, var6, null);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int[] var8 = TextComponent.æ();
      int var9 = var5;
      CheckBoxComponent var10 = this;
      boolean var10001 = WindowContent.isHovered(var1, var3);
      if (var8 == null) {
         if (var10001) {
            if (var8 != null) {
               return (var9 != 0);
            }

            if (var9 == 0) {
               int var10003;
               label44: {
                  var10003 = getValue();
                  if (var8 == null) {
                     if (var10003 == 0) {
                        var10003 = 3 >> 1;
                        int var12 = 3 >> 1;
                        break label44;
                     }

                     var10003 = 0;
                  }

                  boolean var10005 = true;
               }

               setValue((var10003 != 0));
               if (var8 != null || var10.valueConsumer != null) {
                  Consumer.accept(getValue());
               }
            }
         }

         var10001 = false;
         boolean var11 = true;
      }

      return var10001;
   }

   public void setValueConsumer(Consumer<Boolean> var1) {
      Consumer var9 = var1;
      CheckBoxComponent var10 = this;
      Consumer var8 = var9;
      var10.valueConsumer = var8;
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public CheckBoxComponent(Window var1, String var2, boolean var3) {
      boolean var4 = var3;
      CheckBoxComponent var5 = this;
      this(var1, 12.0, var2, var4, null);
   }

   public double getSize() {
      return this.size;
   }

   @Override
   public double getWidth() {
      double var10000 = this.size + 2.0;
      return WindowContent.getFontRenderer() + IFontRenderer.getStringWidth(this.label);
   }

   public String getLabel() {
      return this.label;
   }

   public CheckBoxComponent(Window var1, double var2, String var4, boolean var5, Consumer<Boolean> var6) {
      Consumer var16 = var6;
      CheckBoxComponent var17 = this;
      this(var1);
      var17.size = var2;
      String var13 = var4;
      var17.label = var13;
      boolean var14 = var5;
      var17.value = var14;
      Consumer var15 = var16;
      var17.valueConsumer = var15;
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   public void setValue(boolean var1) {
      boolean var9 = var1;
      CheckBoxComponent var10 = this;
      boolean var8 = var9;
      var10.value = var8;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
