package org.rusherhack.client.api.ui.window.content.component;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;

public final class ComboBoxComponent extends WindowContent {
   private boolean ю;
   private final ArrayList<String> ѽ;
   private String CommandImpl6;
   private double Module_228DA0;
   private Consumer<String> C_01EA;

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   public void setHeight(double var1) {
      double var9 = var1;
      this.Module_228DA0 = var9;
   }

   public void setOpen(boolean var1) {
      boolean var9 = var1;
      ComboBoxComponent var10 = this;
      boolean var8 = var9;
      var10.ю = var8;
   }

   public boolean isOpen() {
      return this.ю;
   }

   public List<String> getOptions() {
      return this.ѽ;
   }

   public ComboBoxComponent(Window var1, String... var2) {
      String[] var3 = var2;
      ComboBoxComponent var4 = this;
      this(var1, var3, null);
   }

   public void setCallback(Consumer<String> var1) {
      Consumer var9 = var1;
      ComboBoxComponent var10 = this;
      Consumer var8 = var9;
      var10.C_01EA = var8;
   }

   @Override
   public void unfocus() {
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      setOpen((var10001 != 0));
   }

   public ComboBoxComponent(Window var1, Enum<?> var2) {
      Enum var3 = var2;
      ComboBoxComponent var4 = this;
      this(var1, (String[])Arrays.stream((Enum[])var3.getClass().getEnumConstants()).map(Enum::name).toArray(), null);
   }

   public Consumer<String> getCallback() {
      return this.C_01EA;
   }

   @Override
   public double getHeight() {
      return this.Module_228DA0;
   }

   @Override
   public double getWidth() {
      int[] var10000 = TextComponent.æ();
      Object var4 = 0.0;
      int[] var3 = var10000;
      Iterator var10 = ArrayList.iterator();

      Iterator var10002;
      while (true) {
         if (Iterator.hasNext()) {
            var10002 = var10;
            String var7 = (String)Iterator.next();
            WindowContent.getFontRenderer();
            Object var8;
            Object var10005 = var8 = IFontRenderer.getStringWidth(var7);
            if (var3 != null) {
               break;
            }

            if (var3 == null) {
               if (var10005 <= var4) {
                  continue;
               }

               var10005 = var8;
            }

            var4 = var10005;
            if (var3 == null) {
               continue;
            }
         }

         var10002 = (Iterator)var4;
         break;
      }

      return (double)var10002;
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public String getSelected() {
      int[] var3 = TextComponent.æ();
      Serializable var10000 = this.CommandImpl6;
      if (var3 == null) {
         if (this.CommandImpl6 != null) {
            return this.CommandImpl6;
         }

         var10000 = this.ѽ;
         int var10001 = 3 ^ 3;
         boolean var10003 = true;
         String var4 = (String)ArrayList.get(var10001);
      }

      return var10000;
   }

   public ComboBoxComponent(Window var1, String[] var2, Consumer<String> var3) {
      String[] var16 = var2;
      ComboBoxComponent var17 = this;
      int var10002 = 2 & 5;
      this(var1);
      var17.ѽ = new ArrayList<>();
      Object var10 = null;
      var17.CommandImpl6 = (String)var10;
      boolean var10004 = true;
      int var11 = var10002;
      var17.ю = (var11 != 0);
      ArrayList.addAll(Arrays.asList(var16));
      int var10008 = 3 ^ 3;
      boolean var10010 = true;
      String var12 = var16[var10008];
      var17.CommandImpl6 = var12;
      double var13 = 12.0;
      var17.Module_228DA0 = var13;
      Consumer var15 = var3;
      var17.C_01EA = var15;
   }

   public String getSelectedOption() {
      return getSelected();
   }

   public void setSelected(String var1) {
      String var12 = var1;
      ComboBoxComponent var13 = this;
      TextComponent.æ();
      ArrayList var10001 = var13.ѽ;
      Iterator var5 = ArrayList.iterator();
      ArrayList var4 = var10001;

      label38:
      while (Iterator.hasNext()) {
         Object var10003 = Iterator.next();

         while (true) {
            String var6;
            var10003 = var6 = (String)var10003;
            if (!String.equalsIgnoreCase(var12)) {
               break;
            }

            var12 = var6;
            if (var4 == null) {
               break label38;
            }
         }
      }

      if (ArrayList.contains(var12)) {
         String var11 = var12;
         var13.CommandImpl6 = var11;
         Consumer var10004 = getCallback();
         if (var4 == null) {
            if (var10004 == null) {
               return;
            }

            getCallback();
         }

         Consumer.accept(getSelectedOption());
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
