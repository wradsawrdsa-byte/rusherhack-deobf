package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.setting.Setting;

public final class ListHudElement$ListItem$6 extends ListHudElement$ListItem {
   public final JsonSerializableImpl2 RenderImpl6;
   private static final Map e = new HashMap(13);

   @Override
   public double getHeight() {
      boolean var3 = ListHudElementImpl4.AutoEat();
      ListHudElement$ListItem$6 var6 = this;
      double var4 = var6.getHeight();
      if (!var3) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return var4;
         }
      }

      IFontRenderer var7 = ListHudElement$ListItem.getFontRenderer();
      double var10003 = IFontRenderer.getFontHeight() + 1.0;
      return var6.RenderImpl6 + JsonSerializableImpl2.RusherhackImpl11() * List.size();
   }

   @Override
   public void render(RenderContext var1, int var2) {
      boolean var5 = ListHudElementImpl4.AutoEat();
      ListHudElement$ListItem$6 var9 = this;
      var9.render(var1, var2);
      if (!var5) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      IFontRenderer var21 = ListHudElement$ListItem.getFontRenderer();
      double var6 = IFontRenderer.getFontHeight() + 1.0;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      int var8 = var10002;

      while (JsonSerializableImpl2.RusherhackImpl11() < List.size()) {
         JsonSerializableImpl2.RusherhackImpl11();
         String var19 = (String)List.get(var8);
         int var10009 = 2 ^ 3;
         class_5250 var20 = class_2561.method_43470(var8 + (2 ^ 3) + ". " + var19);
         int var14 = ListHudElement$ListItem.getColor(var2);
         ListHudElement$ListItem$6 var16 = var9;
         double var18 = var6;
         IFontRenderer.drawString((class_5348)10.0, var18, (double)var16, var14);
         double var10011 = IFontRenderer.getFontHeight();
         var8++;
         var6 = var21 + (var10011 + 1.0);
      }
   }

   @Override
   public boolean shouldRemove() {
      boolean var3 = ListHudElementImpl4.AutoEat();
      if (!ListHudElementImpl5.ƅ(this.RenderImpl6)) {
         int var4 = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   @Override
   public class_2561 getText() {
      String var10003;
      label33: {
         Object var3 = ListHudElementImpl4.AutoEat();
         ListHudElement$ListItem$6 var5 = this;
         org.rusherhack.client.RusherhackImpl49.Module_A8B988();
         IKey var4;
         IKey var10002 = var4 = BindManagerBase.getBind(var5.RenderImpl6);
         var10003 = (String)var3;
         if (var3 == false) {
            if (var10002 instanceof NullKey) {
               EnchantReference.$("7_ ^7_&");
               break label33;
            }

            var10002 = var4;
         }

         label25: {
            var7 = var10002 instanceof KeyboardKey;
            if (var3 == false) {
               if (var7 == 0) {
                  var7 = 2 ^ 3;
                  int var8 = 2 ^ 3;
                  break label25;
               }

               var7 = 0;
            }

            boolean var10005 = true;
         }

         var10003 = IKey.getLabel((var7 != 0));
      }

      String var6 = var10003;
      return class_2561.method_43470(JsonSerializableImpl2.getName() + " - " + var6);
   }

   @Override
   public double getWidth() {
      boolean var3 = ListHudElementImpl4.Module_46A647();
      ListHudElement$ListItem$6 var7 = this;
      double var4 = var7.getWidth();
      if (var3) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            double var15;
            return var15;
         }
      }

      IFontRenderer var8 = ListHudElement$ListItem.getFontRenderer();
      double var13 = (double)(2 & 5);
      boolean var10003 = true;
      double var11 = var13;

      double var10006;
      while (JsonSerializableImpl2.RusherhackImpl11() < List.size()) {
         JsonSerializableImpl2.RusherhackImpl11();
         String var6 = (String)List.get((int)var11);
         int var10008 = 3 & 5;
         var6 = var11 + (3 & 5) + ". " + var6;
         double var9;
         var10006 = var9 = IFontRenderer.getStringWidth(var6) + 10.0;
         if (!var3) {
            break;
         }

         double var14;
         var10006 = (double)((var14 = var10006 - var4) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1));
         if (var3) {
            if (var10006 > 0) {
               var4 = var9;
            }

            var10006 = ++var11;
         }
      }

      return var10006;
   }

   public ListHudElement$ListItem$6(ListHudElementImpl5 var1, ListHudElement var2, JsonSerializableImpl2 var3) {
      JsonSerializableImpl2 var4 = var3;
      ListHudElement$ListItem$6 var5 = this;
      this(var5.ä = var1, var2);
      var5.RenderImpl6 = var4;
   }

   private static class_151 a(class_151 var0) {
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
